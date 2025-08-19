package com.bytedance.android.livesdk.widget.crop;

import X.C071K;
import X.C071L;
import X.C0QAJ;
import X.C1480860oWv;
import X.C1481020oXB;
import X.C1481060oXF;
import X.C2295061Elh;
import X.C538000Kwd;
import X.InterfaceC2295071Eli;
import android.app.Dialog;
import android.content.DialogInterface;
import android.graphics.Bitmap;
import android.graphics.Rect;
import android.graphics.RectF;
import android.net.Uri;
import android.os.Bundle;
import android.view.View;
import android.view.Window;
import com.GlobalProxyLancet;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.utils.FileUtils;
import com.bytedance.android.live.ui.IVideoThemeView;
import com.bytedance.android.livesdk.radio.VideoThemeView;
import com.bytedance.android.livesdkapi.depend.model.live.audio.ThemeShowArea;
import com.bytedance.android.livesdkapi.depend.model.live.audio.VoiceLiveTheme;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import java.io.File;
import java.io.IOException;
import java.util.List;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt___RangesKt;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes46.dex */
public final class CustomThemeCropFragment extends AbsCropFragment {
    public static final C1481020oXB Companion = new Object() { // from class: X.0oXB
    };
    public static String TAG = VoiceLiveTheme.TAG;
    public boolean isOval;
    public VideoThemeView mCoverVideo;
    public PreviewBoxViewV2 mCoverWindow;
    public Rect mPreviewRect;
    public int mRectMargin;
    public boolean mReturnFlag;
    public Rect mWindowRect;
    public final int maxBitmapSize;
    public final boolean needCompress;
    public Uri originalUri;
    public String mEnterFrom = "";
    public int mMinCropWidth = 750;
    public int mMinCropHeight = 750;
    public float mRectRatio = 1.0f;
    public final boolean mCancelable = true;
    public final int mLayoutId = R.layout.__res_0x7f0d3901;
    public final C1481060oXF mUpLoadListener = new C0QAJ() { // from class: X.0oXF
        @Override // X.C0QAJ
        public final void LIZ() {
            this.LIZ.dismiss();
        }

        @Override // X.C0QAJ
        public final void t0() {
            this.LIZ.dismiss();
        }
    };

    @Override // com.bytedance.android.livesdk.widget.crop.AbsCropFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneFullName() {
        return "com/bytedance/android/livesdk/widget/crop/CustomThemeCropFragment";
    }

    @Override // com.bytedance.android.livesdk.widget.crop.AbsCropFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneSimpleName() {
        return "CustomThemeCropFragment";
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

    public final boolean isVideoFile() {
        return FileUtils.isVideo(new File(getOriginPath()));
    }

    @Override // com.bytedance.android.livesdk.widget.crop.AbsCropFragment
    public void bindOtherViewsById() {
        View mRootView = getMRootView();
        if (mRootView != null) {
            this.mCoverVideo = (VideoThemeView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(mRootView, R.id._0_m_res_0x7f0ab13a);
            this.mCoverWindow = (PreviewBoxViewV2) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(mRootView, R.id._0_0_res_0x7f0ab198);
        }
    }

    public final boolean isGifFile() {
        List listSplit$default = StringsKt__StringsKt.split$default((CharSequence) getOriginPath(), new String[]{"."}, false, 0, 6, (Object) null);
        if (!"gif".equals(listSplit$default.get(listSplit$default.size() - 1))) {
            return false;
        }
        return true;
    }

    public final C2295061Elh saveToFile() throws IOException {
        String absolutePath;
        System.currentTimeMillis();
        File fileLJII = C1480860oWv.LJII(getActivity(), "head");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("liveCoverCrop_");
        sb.append(System.currentTimeMillis());
        sb.append(".png");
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
        String str = TAG;
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("saveToFile:");
        if (zLIZIZ) {
            absolutePath = file.getAbsolutePath();
        } else {
            absolutePath = "null";
        }
        sb2.append(absolutePath);
        ALogger.d(str, StringBuilderCache.release(sb2));
        String str2 = TAG;
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append("saveBitmapToSD status: ");
        sb3.append(zLIZIZ);
        sb3.append(' ');
        sb3.append(file.length());
        ALogger.d(str2, StringBuilderCache.release(sb3));
        System.currentTimeMillis();
        if (zLIZIZ) {
            absolutePath2 = file.getAbsolutePath();
        }
        return new C2295061Elh(absolutePath2, R.string.__res_0x7f11aa39);
    }

    /* JADX WARN: Code restructure failed: missing block: B:63:0x0116, code lost:
    
        if (r0 == null) goto L64;
     */
    @Override // com.bytedance.android.livesdk.widget.crop.AbsCropFragment
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void initView() throws java.io.IOException {
        /*
            Method dump skipped, instructions count: 290
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.widget.crop.CustomThemeCropFragment.initView():void");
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

    private final void previewCoverVideo(String str) {
        if (this.mCoverVideo == null) {
            return;
        }
        PinchImageView mCropImage = getMCropImage();
        if (mCropImage != null) {
            mCropImage.setVisibility(8);
        }
        VideoThemeView videoThemeView = this.mCoverVideo;
        Intrinsics.checkNotNull(videoThemeView);
        videoThemeView.setVisibility(0);
        VideoThemeView videoThemeView2 = this.mCoverVideo;
        Intrinsics.checkNotNull(videoThemeView2);
        IVideoThemeView.DefaultImpls.startPlay$default(videoThemeView2, str, "", null, 4, null);
    }

    @Override // androidx.fragment.app.Fragment
    public void onActivityCreated(Bundle bundle) {
        Window window;
        Window window2;
        View viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView;
        Window window3;
        super.onActivityCreated(bundle);
        Dialog dialog = getDialog();
        if (dialog != null && (window3 = dialog.getWindow()) != null) {
            window3.setLayout(-1, -1);
        }
        C071L c071l = C071K.LIZJ;
        c071l.LIZ();
        c071l.LIZ();
        Dialog dialog2 = getDialog();
        if (dialog2 != null && (window2 = dialog2.getWindow()) != null && (viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(window2)) != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_setSystemUiVisibility(viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView, 5894);
        }
        Dialog dialog3 = getDialog();
        if (dialog3 != null && (window = dialog3.getWindow()) != null) {
            window.setStatusBarColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#D90f0f0f"));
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

    public final ThemeShowArea getVideoFileShowArea(Rect rect) {
        if (rect == null) {
            return null;
        }
        ThemeShowArea themeShowArea = new ThemeShowArea();
        float f = rect.right - rect.left;
        Intrinsics.checkNotNull(this.mCoverVideo);
        float f2 = 100000;
        themeShowArea.setW((long) ((f / r0.getShowWidth()) * f2));
        float f3 = rect.bottom - rect.top;
        Intrinsics.checkNotNull(this.mCoverVideo);
        themeShowArea.setH((long) ((f3 / r0.getShowHeight()) * f2));
        Intrinsics.checkNotNull(this.mCoverVideo);
        float f4 = 2;
        float showWidth = (r0.getShowWidth() - (rect.right - rect.left)) / f4;
        Intrinsics.checkNotNull(this.mCoverVideo);
        themeShowArea.setX((long) ((showWidth / r0.getShowWidth()) * f2));
        VideoThemeView videoThemeView = this.mCoverVideo;
        Intrinsics.checkNotNull(videoThemeView);
        if (videoThemeView.getShowDirection() == 0) {
            themeShowArea.setY(0L);
            return themeShowArea;
        }
        Intrinsics.checkNotNull(this.mCoverVideo);
        float showHeight = (r0.getShowHeight() - (rect.bottom - rect.top)) / f4;
        Intrinsics.checkNotNull(this.mCoverVideo);
        themeShowArea.setY((long) ((showHeight / r0.getShowHeight()) * f2));
        return themeShowArea;
    }

    private final Pair<Bitmap, Integer> getCropBitmap(PinchImageView pinchImageView, Bitmap bitmap) {
        if (pinchImageView != null && bitmap != null) {
            RectF rectFLJIIIIZZ = pinchImageView.LJIIIIZZ(null);
            if (this.mWindowRect == null) {
                ALogger.d(TAG, "getCropBitmap mWindowRect is null");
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
            Bitmap bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap(bitmap, iCoerceAtLeast, iCoerceAtLeast2, iCoerceAtMost, iCoerceAtMost2);
            Intrinsics.checkNotNullExpressionValue(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap, "createBitmap(...)");
            if (C538000Kwd.LIZ(iCoerceAtLeast, iCoerceAtLeast2, bitmap, bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap)) {
                z = true;
            }
            if (z) {
                String str = TAG;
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
                ALogger.i(str, StringBuilderCache.release(sb));
            } else {
                String str2 = TAG;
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
                ALogger.e(str2, StringBuilderCache.release(sb2));
            }
            return new Pair<>(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap, Integer.valueOf(R.string.__res_0x7f11a02c));
        }
        return new Pair<>(null, -1);
    }
}
