package com.bytedance.android.livesdk.widget.crop;

import X.C071K;
import X.C1480860oWv;
import X.C1481010oXA;
import X.C1621630sBy;
import X.C1637570sbg;
import X.C21284818Bf;
import X.C2295061Elh;
import X.C289910BHu;
import X.C538000Kwd;
import X.C945080aal;
import Y.ACListenerS43S0100000_6;
import Y.AConsumerS136S0100000_49;
import android.app.Dialog;
import android.content.DialogInterface;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;
import android.net.Uri;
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
import com.bytedance.android.live.core.utils.rxutils.RxUtil;
import com.bytedance.android.live.effect.event.ReleaseSensitivePermissionEvent;
import com.bytedance.android.live.effect.event.ReleaseStatus;
import com.bytedance.android.live.network.LiveClient;
import com.bytedance.android.livesdk.business.stateservice.api.StateServiceApi;
import com.bytedance.android.livesdk.chatroom.ui.DouyinLoadingLayout;
import com.bytedance.android.livesdk.rxbus.RxBus;
import com.bytedance.android.livesdk.sharedpref.LivePluginProperties;
import com.bytedance.android.livesdk.sharedpref.PluginProperty;
import com.bytedance.android.livesdk.widget.crop.CustomPortraitCropFragment;
import com.bytedance.android.livesdk.widget.crop.PinchImageView;
import com.bytedance.android.livesdk.widget.crop.PreviewBoxView;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.BitmapUtils;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.retrofit2.mime.MultipartTypedOutput;
import com.bytedance.retrofit2.mime.TypedFile;
import com.ss.android.ugc.aweme.R;
import com.xiaomi.mipush.sdk.Constants;
import io.reactivex.Observable;
import io.reactivex.disposables.Disposable;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.nio.charset.Charset;
import java.security.MessageDigest;
import java.util.Arrays;
import java.util.Random;
import kotlin.Pair;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS521S0200000_49;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt___RangesKt;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes46.dex */
public class CustomPortraitCropFragment extends AbsCropFragment {
    public Disposable disposable;
    public final boolean mCancelable;
    public Uri mFileUri;
    public int mPortraitType;
    public int mRectMargin;
    public ImageView mReset;
    public Rect mWindowRect;
    public static final C1481010oXA Companion = new Object() { // from class: X.0oXA
    };
    public static final int DRAW_RECT_X1 = C1621630sBy.LIZJ(185.0f);
    public static final int DRAW_RECT_Y1 = C1621630sBy.LIZJ(2.0f);
    public static final int DRAW_RECT_X2 = C1621630sBy.LIZJ(327.0f);
    public static final int DRAW_RECT_Y2 = C1621630sBy.LIZJ(144.0f);
    public String mRequestPage = "";
    public String mCoverStatus = "";
    public final int mLayoutId = R.layout.__res_0x7f0d38fe;
    public final boolean needCompress = true;
    public final int maxBitmapSize = 1048576;

    @Override // com.bytedance.android.livesdk.widget.crop.AbsCropFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneFullName() {
        return "com/bytedance/android/livesdk/widget/crop/CustomPortraitCropFragment";
    }

    @Override // com.bytedance.android.livesdk.widget.crop.AbsCropFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneSimpleName() {
        return "CustomPortraitCropFragment";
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

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onDestroyView() {
        Disposable disposable = this.disposable;
        if (disposable != null) {
            disposable.dispose();
        }
        super.onDestroyView();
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
                textView.setText("图片处理中");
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
            mPreviewWindow.addOnLayoutChangeListener(new View.OnLayoutChangeListener() { // from class: X.1Eln
                @Override // android.view.View.OnLayoutChangeListener
                public final void onLayoutChange(View view, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
                    Rect visibleRect;
                    CustomPortraitCropFragment customPortraitCropFragment = this.a;
                    if (customPortraitCropFragment.mWindowRect == null) {
                        PreviewBoxView mPreviewWindow2 = customPortraitCropFragment.getMPreviewWindow();
                        if (mPreviewWindow2 != null) {
                            visibleRect = mPreviewWindow2.getVisibleRect();
                        } else {
                            visibleRect = null;
                        }
                        customPortraitCropFragment.mWindowRect = visibleRect;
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
            mPreviewWindow2.f = 1.0f;
            mPreviewWindow2.h = true;
            mPreviewWindow2.d = this.mRectMargin;
            mPreviewWindow2.k = 0.7f;
            Bitmap bitmapLIZLLL = C1621630sBy.LIZLLL(R.drawable.__res_0x7f0866b2);
            RectF rectF = new RectF(22.0f, 5.0f, 321.0f, 339.0f);
            mPreviewWindow2.n = bitmapLIZLLL;
            mPreviewWindow2.o = rectF;
            mPreviewWindow2.setTopOffset((int) C1621630sBy.LIZIZ(147.0f));
        }
        PinchImageView mCropImage2 = getMCropImage();
        if (mCropImage2 != null) {
            mCropImage2.setNeedScaleToMin(true);
        }
        TextView mCancel = getMCancel();
        if (mCancel != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(mCancel, new ACListenerS43S0100000_6(this, 302));
        }
        TextView mConfirm = getMConfirm();
        if (mConfirm != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(mConfirm, new ACListenerS43S0100000_6(this, 303));
        }
        ImageView imageView = this.mReset;
        if (imageView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mReset");
            imageView = null;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(imageView, new ACListenerS43S0100000_6(this, 304));
    }

    public final C2295061Elh saveToFile() throws IOException {
        String absolutePath;
        File fileLJII = C1480860oWv.LJII(getActivity(), "head");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("livePanelCrop.png_");
        sb.append(System.currentTimeMillis());
        File file = new File(fileLJII, StringBuilderCache.release(sb));
        Pair<Bitmap, Integer> croppedBitmap = getCroppedBitmap(getMCropImage(), getOriginalBitmap());
        Bitmap first = croppedBitmap.getFirst();
        String absolutePath2 = null;
        if (first == null) {
            return new C2295061Elh(null, croppedBitmap.getSecond().intValue());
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
        ALogger.d("CustomPanelCropFragment", StringBuilderCache.release(sb2));
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append("saveBitmapToSD status: ");
        sb3.append(zLIZIZ);
        sb3.append(' ');
        sb3.append(file.length());
        ALogger.d("CustomPanelCropFragment", StringBuilderCache.release(sb3));
        if (zLIZIZ) {
            absolutePath2 = file.getAbsolutePath();
        }
        return new C2295061Elh(absolutePath2, R.string.__res_0x7f11aa39);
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

    public final Bitmap getFormattedBitmap(Bitmap bitmap) {
        int iLIZJ = C1621630sBy.LIZJ(142.0f);
        Bitmap bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap(iLIZJ, iLIZJ, Bitmap.Config.ARGB_8888);
        Intrinsics.checkNotNullExpressionValue(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap, "createBitmap(...)");
        Canvas canvas = new Canvas(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap);
        int width = bitmap.getWidth();
        int height = bitmap.getHeight();
        Paint paint = new Paint();
        if (width >= height) {
            Bitmap bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createScaledBitmap = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_createScaledBitmap(bitmap, iLIZJ, (height * iLIZJ) / width, true);
            Intrinsics.checkNotNullExpressionValue(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createScaledBitmap, "createScaledBitmap(...)");
            canvas.drawBitmap(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createScaledBitmap, 0.0f, (iLIZJ - r6) / 2.0f, paint);
            return bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap;
        }
        Bitmap bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createScaledBitmap2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_createScaledBitmap(bitmap, (width * iLIZJ) / height, iLIZJ, true);
        Intrinsics.checkNotNullExpressionValue(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createScaledBitmap2, "createScaledBitmap(...)");
        canvas.drawBitmap(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createScaledBitmap2, (iLIZJ - r7) / 2.0f, 0.0f, paint);
        return bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap;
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
            this.mRectMargin = arguments.getInt("rectMargin");
            String string2 = arguments.getString("requestPage");
            if (string2 == null) {
                string2 = "";
            }
            this.mRequestPage = string2;
            String string3 = arguments.getString("coverStatus");
            if (string3 != null) {
                str = string3;
            }
            this.mCoverStatus = str;
            this.mPortraitType = arguments.getInt("portraitType");
            String string4 = arguments.getString("originalUri");
            if (string4 != null && (!StringsKt__StringsKt.isBlank(string4))) {
                try {
                    this.mFileUri = Uri.parse(string4);
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.b.a.li.w.cro2.cus9", "oc", "java/lang/Exception", ProfileManager.VERSION);
                }
            }
        }
    }

    public final String saveBitmapToCache(Bitmap bitmap) {
        StringBuilder sb;
        FileOutputStream fileOutputStream;
        File fileLJII = C1480860oWv.LJII(getActivity(), "head");
        PluginProperty<String> pluginProperty = LivePluginProperties.LIVE_VIP_EMOJI_CACHE_FILE_NAME;
        File file = new File(fileLJII, pluginProperty.LIZ());
        String str = "liveVipEmojiTemplateCache.png_" + System.currentTimeMillis();
        File file2 = new File(fileLJII, str);
        FileOutputStream fileOutputStream2 = null;
        try {
            try {
                fileOutputStream = new FileOutputStream(file2);
            } catch (Throwable th) {
                th = th;
            }
        } catch (Exception e) {
            e = e;
        }
        try {
            if (bitmap.compress(Bitmap.CompressFormat.PNG, 100, fileOutputStream)) {
                if (file.exists()) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_delete(file);
                }
                pluginProperty.getClass();
                C289910BHu.LJ(pluginProperty, str);
            }
            fileOutputStream.flush();
            try {
                fileOutputStream.close();
                return str;
            } catch (Exception e2) {
                e = e2;
                CatcherTrace.reportThrowable(e, "c.b.a.li.w.cro2.cus9", "sabittca", "java/lang/Exception", ProfileManager.VERSION);
                sb = new StringBuilder("Save formatted portrait bitmap error: ");
                sb.append(e.getMessage());
                ALogger.e("CustomPanelCropFragment", sb.toString());
                return str;
            }
        } catch (Exception e3) {
            e = e3;
            fileOutputStream2 = fileOutputStream;
            CatcherTrace.reportThrowable(e, "c.b.a.li.w.cro2.cus9", "sabittca", "java/lang/Exception", ProfileManager.VERSION);
            ALogger.e("CustomPanelCropFragment", "Save formatted portrait bitmap error: " + e.getMessage());
            if (fileOutputStream2 != null) {
                try {
                    fileOutputStream2.close();
                    return str;
                } catch (Exception e4) {
                    e = e4;
                    CatcherTrace.reportThrowable(e, "c.b.a.li.w.cro2.cus9", "sabittca", "java/lang/Exception", ProfileManager.VERSION);
                    sb = new StringBuilder("Save formatted portrait bitmap error: ");
                    sb.append(e.getMessage());
                    ALogger.e("CustomPanelCropFragment", sb.toString());
                    return str;
                }
            }
            return str;
        } catch (Throwable th2) {
            th = th2;
            fileOutputStream2 = fileOutputStream;
            if (fileOutputStream2 != null) {
                try {
                    fileOutputStream2.close();
                    throw th;
                } catch (Exception e5) {
                    CatcherTrace.reportThrowable(e5, "c.b.a.li.w.cro2.cus9", "sabittca", "java/lang/Exception", ProfileManager.VERSION);
                    ALogger.e("CustomPanelCropFragment", "Save formatted portrait bitmap error: " + e5.getMessage());
                    throw th;
                }
            }
            throw th;
        }
    }

    public final void getPortraitBackground(File file) {
        MultipartTypedOutput multipartTypedOutput = new MultipartTypedOutput();
        multipartTypedOutput.addPart("file", new TypedFile("multipart/form-data", file));
        String str = String.format("%d", Arrays.copyOf(new Object[]{Integer.valueOf(Math.abs(new Random().nextInt()))}, 1));
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        String timeStamp = String.valueOf(System.currentTimeMillis() / 1000);
        Intrinsics.checkNotNullParameter(timeStamp, "timeStamp");
        String[] strArr = {str, timeStamp, "6557d74a6af711edaf2200163e086e03"};
        Arrays.sort(strArr);
        String strRelease = "";
        int i = 0;
        do {
            String str2 = strArr[i];
            StringBuilder sb = StringBuilderCache.get();
            sb.append(strRelease);
            sb.append(str2);
            strRelease = StringBuilderCache.release(sb);
            i++;
        } while (i < 3);
        MessageDigest messageDigest = MessageDigest.getInstance("SHA-1");
        Charset charsetForName = Charset.forName("UTF-8");
        Intrinsics.checkNotNullExpressionValue(charsetForName, "forName(...)");
        byte[] bytes = strRelease.getBytes(charsetForName);
        Intrinsics.checkNotNullExpressionValue(bytes, "getBytes(...)");
        messageDigest.update(bytes, 0, strRelease.length());
        byte[] bArrDigest = messageDigest.digest();
        StringBuilder sb2 = new StringBuilder();
        for (byte b : bArrDigest) {
            String str3 = String.format("%02x", Arrays.copyOf(new Object[]{Byte.valueOf(b)}, 1));
            Intrinsics.checkNotNullExpressionValue(str3, "format(...)");
            sb2.append(str3);
        }
        String string = sb2.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        Observable<C21284818Bf> observableUploadPicForSeg = ((StateServiceApi) LiveClient.get().getService(StateServiceApi.class)).uploadPicForSeg("6557ae146af711edaf2200163e086e03", str, timeStamp, string, "saliency_seg", "{}", multipartTypedOutput);
        C1637570sbg c1637570sbg = RxUtil.LIZ;
        this.disposable = observableUploadPicForSeg.compose(new C945080aal()).subscribe(new AConsumerS136S0100000_49((Function1) new ALambdaS521S0200000_49(this, file, 18), 76), new AConsumerS136S0100000_49((Function1) new ALambdaS521S0200000_49(this, file, 19), 76));
    }

    private final Pair<Bitmap, Integer> getCroppedBitmap(PinchImageView pinchImageView, Bitmap bitmap) {
        if (pinchImageView != null && bitmap != null) {
            RectF rectFLJIIIIZZ = pinchImageView.LJIIIIZZ(null);
            if (this.mWindowRect == null) {
                ALogger.d("CustomPanelCropFragment", "getCropBitmap mWindowRect is null");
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
                ALogger.i("CustomPanelCropFragment", StringBuilderCache.release(sb));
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
                ALogger.e("CustomPanelCropFragment", StringBuilderCache.release(sb2));
            }
            return new Pair<>(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap, Integer.valueOf(R.string.__res_0x7f11a02c));
        }
        return new Pair<>(null, -1);
    }
}
