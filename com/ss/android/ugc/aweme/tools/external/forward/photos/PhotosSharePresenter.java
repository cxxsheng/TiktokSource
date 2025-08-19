package com.ss.android.ugc.aweme.tools.external.forward.photos;

import X.C0KW4;
import X.C0L8I;
import X.C0L97;
import X.C2226908hE;
import X.C410370FwG;
import X.C542250L8i;
import X.C542300L8n;
import Y.AConsumerS99S0100000_12;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.text.Layout;
import android.text.TextUtils;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.android.alog.Log;
import com.bytedance.android.live.openplatform.api.model.shelf.ShelfCardInfo;
import com.bytedance.android.ug.UGFileUtilsKt;
import com.bytedance.android.ug.UGPermissionsCert;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.DigestUtils;
import com.bytedance.common.utility.collection.CollectionUtils;
import com.bytedance.ies.dmt.ui.utils.ScreenUtils;
import com.bytedance.lighten.core.Lighten;
import com.bytedance.lighten.core.LightenImageRequestBuilder;
import com.bytedance.lighten.core.listener.ImageLoadListener;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.base.utils.UnitUtils;
import com.ss.android.ugc.aweme.familiar.canvas.StorySourceType;
import com.ss.android.ugc.aweme.profile.FunctoolsKt;
import com.ss.android.ugc.aweme.services.IExternalService;
import com.ss.android.ugc.aweme.services.external.ui.CanvasNewStyleConfig;
import com.ss.android.ugc.aweme.services.external.ui.CanvasNewStyleInputParam;
import com.ss.android.ugc.aweme.services.external.ui.IStoryService;
import com.ss.android.ugc.aweme.services.share_story.VideoShareToDailyListener;
import com.ss.android.ugc.aweme.tools.external.forward.photos.PhotosSharePresenter;
import com.ss.android.ugc.aweme.utils.FileUtils;
import com.ss.android.ugc.aweme.utils.Md5Utils;
import com.ss.ugc.aweme.sharetostory.ShareImageToStoryModel;
import io.reactivex.Observable;
import io.reactivex.ObservableEmitter;
import io.reactivex.ObservableOnSubscribe;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.schedulers.Schedulers;
import java.io.File;
import java.io.IOException;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.Triple;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS309S0000000_12;
import kotlin.jvm.internal.ALambdaS235S0300000_12;
import kotlin.jvm.internal.ALambdaS896S0100000_12;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes5.dex */
public final class PhotosSharePresenter {
    public static float LJIIJ = 1.0f;
    public final Context LIZ;
    public final ShareImageToStoryModel LIZIZ;
    public final int LIZJ;
    public final VideoShareToDailyListener LIZLLL;
    public final C542300L8n LJ;
    public final String LJFF;
    public final Function1<C0L8I, Unit> LJI;
    public Pair<Integer, Integer> LJII;
    public final Lazy LJIIIIZZ;
    public final C0L8I LJIIIZ;

    public final int LJ() {
        if (Intrinsics.areEqual(this.LIZIZ.getExtraInfo().get("authorUid"), AccountProxyService.userService().getCurUserId())) {
            StorySourceType.Companion.getClass();
            return StorySourceType.SHARE_SELF_VIDEO.getType();
        }
        StorySourceType.Companion.getClass();
        return StorySourceType.SHARE_OTHERS_VIDEO.getType();
    }

    public final Pair<Float, Float> LIZLLL() {
        Triple<Integer, Integer, Float> tripleLIZ = LIZ();
        tripleLIZ.getFirst().intValue();
        int iIntValue = tripleLIZ.getSecond().intValue();
        float fFloatValue = tripleLIZ.getThird().floatValue();
        this.LJII.getFirst().intValue();
        return new Pair<>(Float.valueOf((1 - fFloatValue) * 0.5f), Float.valueOf((((iIntValue / 2.0f) + UnitUtils.dp2px(2.0d)) / this.LJII.getSecond().intValue()) + 0.5f));
    }

    public final float LJFF() {
        return (((((this.LJII.getSecond().intValue() - r2.getSecond().intValue()) / 2) + ((int) FunctoolsKt.LIZJ(13))) + LIZ().getSecond().floatValue()) + 110) / this.LJII.getSecond().intValue();
    }

    public final Triple<Integer, Integer, Float> LIZ() {
        int iFloatValue;
        int iCeil;
        int iCeil2;
        Float height;
        Float width;
        this.LJIIIZ.getClass();
        ShareImageToStoryModel shareImageToStoryModel = this.LIZIZ;
        int iFloatValue2 = 0;
        if (shareImageToStoryModel != null && (width = shareImageToStoryModel.getWidth()) != null) {
            iFloatValue = (int) width.floatValue();
        } else {
            iFloatValue = 0;
        }
        this.LJIIIZ.getClass();
        ShareImageToStoryModel shareImageToStoryModel2 = this.LIZIZ;
        if (shareImageToStoryModel2 != null && (height = shareImageToStoryModel2.getHeight()) != null) {
            iFloatValue2 = (int) height.floatValue();
        }
        int iIntValue = this.LJII.getFirst().intValue();
        int iIntValue2 = this.LJII.getSecond().intValue();
        if (iFloatValue2 != 0 && iFloatValue != 0 && iIntValue != 0 && iIntValue2 != 0) {
            float f = LJIIJ * 0.58f;
            float f2 = iIntValue2;
            float f3 = iIntValue;
            float f4 = f3 * f;
            if (f2 * f < (iFloatValue2 / iFloatValue) * f4) {
                f = ((f2 * (iFloatValue / iFloatValue2)) * f) / f3;
                iCeil = (int) Math.ceil(r1 * r4);
                iCeil2 = (int) Math.ceil(r4);
            } else {
                iCeil = (int) Math.ceil(f4);
                iCeil2 = (int) Math.ceil(f4 / (iFloatValue / iFloatValue2));
            }
            return new Triple<>(Integer.valueOf(iCeil), Integer.valueOf(iCeil2), Float.valueOf(f));
        }
        return new Triple<>(Integer.valueOf(iFloatValue), Integer.valueOf(iFloatValue2), Float.valueOf(0.5f));
    }

    public final String LIZJ() {
        if (TextUtils.isEmpty(this.LIZIZ.getTitle1())) {
            return "";
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append(this.LIZIZ.getTitle1());
        sb.append("");
        String strRelease = StringBuilderCache.release(sb);
        TextView textView = new TextView(this.LIZ);
        textView.setTextSize(13.0f);
        textView.setText(strRelease);
        float desiredWidth = Layout.getDesiredWidth(textView.getText().toString(), 0, textView.getText().length(), textView.getPaint());
        if (desiredWidth > this.LJII.getFirst().floatValue() * 0.58f) {
            float fFloatValue = 1 - ((desiredWidth - (this.LJII.getFirst().floatValue() * 0.58f)) / desiredWidth);
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append(this.LIZIZ.getTitle1());
            sb2.append("");
            int iRoundToInt = MathKt__MathJVMKt.roundToInt(fFloatValue * StringBuilderCache.release(sb2).length());
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append(this.LIZIZ.getTitle1());
            sb3.append("");
            String strSubstring = StringBuilderCache.release(sb3).substring(0, iRoundToInt);
            Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
            return StringsKt__StringsKt.replaceRange((CharSequence) strSubstring, iRoundToInt - 1, iRoundToInt, (CharSequence) "...").toString();
        }
        StringBuilder sb4 = StringBuilderCache.get();
        sb4.append(this.LIZIZ.getTitle1());
        sb4.append("");
        return StringBuilderCache.release(sb4);
    }

    public final void LJIIJ() throws Throwable {
        String str;
        Log.i("SharePhotos", "PhotosSharePresenter.kt: prepareInfo");
        if (C410370FwG.LIZ(this.LIZIZ.getUrlList())) {
            C0L97.LIZIZ(0, "prepareMaterial", this.LJFF);
            C542250L8i.LIZJ(C542250L8i.LIZ(this.LIZIZ));
            this.LIZLLL.onAnyFail();
            return;
        }
        this.LIZLLL.onStart();
        this.LJIIIZ.LJI = Integer.valueOf(this.LIZJ);
        final C2226908hE c2226908hE = new C2226908hE(this.LIZIZ.getResourceUri(), this.LIZIZ.getUrlList());
        if (C0KW4.LIZIZ(c2226908hE.LIZIZ)) {
            try {
                String str2 = null;
                String strCacheDir = IExternalService.Companion.getOrDefault$default(IExternalService.Companion, null, 1, null).configService().cacheConfig().cacheDir();
                List<String> list = c2226908hE.LIZIZ;
                if (list != null) {
                    str = (String) CollectionsKt___CollectionsKt.first((List) list);
                } else {
                    str = null;
                }
                StringBuilder sb = StringBuilderCache.get();
                sb.append(strCacheDir);
                List<String> list2 = c2226908hE.LIZIZ;
                if (list2 != null) {
                    str2 = (String) CollectionsKt___CollectionsKt.first((List) list2);
                }
                sb.append(DigestUtils.md5Hex(str2));
                File fileLIZ = C0KW4.LIZ(str, StringBuilderCache.release(sb));
                if (fileLIZ.exists()) {
                    String resourceUri = this.LIZIZ.getResourceUri();
                    String[] strArr = new String[1];
                    String absolutePath = fileLIZ.getAbsolutePath();
                    if (absolutePath == null) {
                        absolutePath = "";
                    }
                    strArr[0] = absolutePath;
                    LJIIIZ(fileLIZ, new C2226908hE(resourceUri, CollectionsKt__CollectionsKt.arrayListOf(strArr)));
                    return;
                }
                C0L97.LIZIZ(0, "prepareMaterial", this.LJFF);
                C542250L8i.LIZJ(C542250L8i.LIZ(this.LIZIZ));
                this.LIZLLL.onAnyFail();
                return;
            } catch (IOException e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.t.ext.for1.ph.pho18", "pre2i", "java/io/IOException", ProfileManager.VERSION);
                C0L97.LIZIZ(0, "prepareMaterial", this.LJFF);
                C542250L8i.LIZJ(C542250L8i.LIZ(this.LIZIZ));
                this.LIZLLL.onAnyFail();
                return;
            }
        }
        LightenImageRequestBuilder lightenImageRequestBuilderLoad = Lighten.load(c2226908hE);
        lightenImageRequestBuilderLoad.with(this.LIZ);
        lightenImageRequestBuilderLoad.bitmapConfig(Bitmap.Config.ARGB_8888);
        lightenImageRequestBuilderLoad.callerId("slides");
        lightenImageRequestBuilderLoad.loadBitmap(new ImageLoadListener() { // from class: X.0L8b
            @Override // com.bytedance.lighten.core.listener.ImageLoadListener
            public final void onCanceled() {
            }

            @Override // com.bytedance.lighten.core.listener.ImageLoadListener
            public final void onFailed(Throwable th) {
                C0L97.LIZIZ(0, "prepareMaterial", this.LJFF);
                C542250L8i.LIZJ(C542250L8i.LIZ(this.LIZIZ));
                this.LIZLLL.onAnyFail();
            }

            @Override // com.bytedance.lighten.core.listener.ImageLoadListener
            public final void onProgress(float f) {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("SharePhotos-> Lighten onProgress:");
                sb2.append(f);
                Log.i("SharePhotos", StringBuilderCache.release(sb2));
                this.LIZLLL.onProgress((int) f);
            }

            @Override // com.bytedance.lighten.core.listener.ImageLoadListener
            public final void onCompleted(Bitmap bitmap) {
                String title1;
                C1275970jCS.LIZ(bitmap);
                boolean z = false;
                if (bitmap != null && (!bitmap.isRecycled())) {
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getCacheDir(this.LIZ.getApplicationContext()).getAbsolutePath());
                    String str3 = File.separator;
                    sb2.append(str3);
                    sb2.append("picture/memory_cache");
                    FileUtils.LIZJ(StringBuilderCache.release(sb2), false);
                    Context context = this.LIZ;
                    String str4 = c2226908hE.LIZIZ.get(0);
                    Intrinsics.checkNotNullExpressionValue(str4, "get(...)");
                    String coverUrl = str4;
                    Intrinsics.checkNotNullParameter(context, "context");
                    Intrinsics.checkNotNullParameter(coverUrl, "coverUrl");
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getCacheDir(context.getApplicationContext()).getAbsolutePath());
                    sb3.append(str3);
                    sb3.append("picture/memory_cache");
                    String strRelease = StringBuilderCache.release(sb3);
                    FileUtils.LIZJ(strRelease, false);
                    StringBuilder sb4 = StringBuilderCache.get();
                    sb4.append(strRelease);
                    sb4.append(str3);
                    sb4.append(Md5Utils.hexDigest(coverUrl));
                    String strRelease2 = StringBuilderCache.release(sb4);
                    UGFileUtilsKt.saveBitmap(bitmap, strRelease2, UGPermissionsCert.LIZ.getProviderQrcodeCert());
                    File file = new File(strRelease2);
                    if (file.exists()) {
                        PhotosSharePresenter photosSharePresenter = this;
                        photosSharePresenter.LJII(file);
                        C0L8I c0l8i = photosSharePresenter.LJIIIZ;
                        c0l8i.LIZ = file.getAbsolutePath();
                        c0l8i.LIZIZ = photosSharePresenter.LIZJ();
                        Pair<Float, Float> pairLIZLLL = photosSharePresenter.LIZLLL();
                        Intrinsics.checkNotNullParameter(pairLIZLLL, "<set-?>");
                        c0l8i.LIZJ = pairLIZLLL;
                        c0l8i.LJFF = photosSharePresenter.LJ();
                        if (photosSharePresenter.LJ != null) {
                            z = true;
                        }
                        c0l8i.LJIIL = z;
                        String str5 = "";
                        if (photosSharePresenter.LJIIIZ.LJIIL || (title1 = photosSharePresenter.LIZIZ.getTitle1()) == null) {
                            title1 = "";
                        }
                        String title2 = photosSharePresenter.LIZIZ.getTitle2();
                        if (title2 != null) {
                            str5 = title2;
                        }
                        CanvasNewStyleInputParam canvasNewStyleInputParam = new CanvasNewStyleInputParam(title1, str5);
                        canvasNewStyleInputParam.setEffectId(photosSharePresenter.LIZIZ.getEffectId());
                        canvasNewStyleInputParam.setEffectStyleIndex(photosSharePresenter.LIZIZ.getEffectStyleIndex());
                        photosSharePresenter.LJIIJJI(canvasNewStyleInputParam, new ALambdaS235S0300000_12(photosSharePresenter, bitmap, canvasNewStyleInputParam, 91));
                        return;
                    }
                    C0L97.LIZIZ(0, "prepareMaterial", this.LJFF);
                    C542250L8i.LIZJ(C542250L8i.LIZ(this.LIZIZ));
                    this.LIZLLL.onAnyFail();
                    return;
                }
                C0L97.LIZIZ(0, "prepareMaterial", this.LJFF);
                C542250L8i.LIZJ(C542250L8i.LIZ(this.LIZIZ));
                this.LIZLLL.onAnyFail();
            }
        });
    }

    public static String LJIIIIZZ(List list) {
        if (CollectionUtils.isEmpty(list)) {
            return "";
        }
        Intrinsics.checkNotNull(list);
        Iterator it = list.iterator();
        while (it.hasNext()) {
            String str = (String) it.next();
            if (!TextUtils.isEmpty(str)) {
                return str;
            }
        }
        return "";
    }

    public final Pair<Float, Float> LIZIZ(int i) {
        return TuplesKt.to(Float.valueOf(0.5f), Float.valueOf((((((this.LJII.getSecond().intValue() - r3.getSecond().intValue()) / 2) + i) + LIZ().getSecond().floatValue()) + 100) / this.LJII.getSecond().intValue()));
    }

    public final float LJI(float f) {
        float fFloatValue;
        int iIntValue = this.LJII.getFirst().intValue();
        int iIntValue2 = this.LJII.getSecond().intValue();
        Triple<Integer, Integer, Float> tripleLIZ = LIZ();
        if (tripleLIZ.getFirst().intValue() > tripleLIZ.getSecond().intValue()) {
            fFloatValue = (tripleLIZ.getSecond().floatValue() * 1.0f) / ((tripleLIZ.getFirst().floatValue() * 1.0f) / iIntValue);
        } else {
            fFloatValue = iIntValue2;
        }
        return (iIntValue2 - ((int) (fFloatValue * f))) / 2;
    }

    public final void LJII(File file) {
        Float width = this.LIZIZ.getWidth();
        Float height = this.LIZIZ.getHeight();
        if (width == null || Intrinsics.areEqual(width, 0.0f) || height == null || Intrinsics.areEqual(height, 0.0f)) {
            BitmapFactory.Options options = new BitmapFactory.Options();
            options.inJustDecodeBounds = true;
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_decodeFile(file.getAbsolutePath(), options);
            int i = options.outWidth;
            if (i != 0 && options.outHeight != 0) {
                this.LIZIZ.setWidth(Float.valueOf(i));
                this.LIZIZ.setHeight(Float.valueOf(options.outHeight));
            }
        }
    }

    public final void LJIIJJI(final CanvasNewStyleInputParam canvasNewStyleInputParam, Function1<? super CanvasNewStyleConfig, Unit> function1) {
        final IStoryService iStoryServiceStoryService = IExternalService.Companion.getOrDefault$default(IExternalService.Companion, null, 1, null).storyService();
        Observable.create(new ObservableOnSubscribe() { // from class: com.ss.android.ugc.aweme.tools.external.forward.photos.PhotosSharePresenter$prepareVariousStyle$1
            /* JADX WARN: Multi-variable type inference failed */
            @Override // io.reactivex.ObservableOnSubscribe
            public final void subscribe(ObservableEmitter<CanvasNewStyleConfig> emitter) {
                Intrinsics.checkNotNullParameter(emitter, "emitter");
                boolean z = !Intrinsics.areEqual(this.LIZ.LIZIZ.getNeedImageIcon(), Boolean.FALSE);
                Boolean needImageIcon = this.LIZ.LIZIZ.getNeedImageIcon();
                int iBooleanValue = z;
                if (needImageIcon != null) {
                    iBooleanValue = needImageIcon.booleanValue();
                }
                IStoryService iStoryService = iStoryServiceStoryService;
                Context applicationContext = this.LIZ.LIZ.getApplicationContext();
                Intrinsics.checkNotNullExpressionValue(applicationContext, "getApplicationContext(...)");
                iStoryService.getNewStyleEffectPath(applicationContext, canvasNewStyleInputParam, iBooleanValue).subscribe(new AConsumerS99S0100000_12((Function1) new ALambdaS896S0100000_12((ObservableEmitter) emitter, (ObservableEmitter<ShelfCardInfo>) 1018), 107));
            }
        }).observeOn(AndroidSchedulers.mainThread()).subscribeOn(Schedulers.io()).subscribe(new AConsumerS99S0100000_12((Function1) new ALambdaS896S0100000_12((Function1) function1, (Function1<? super Long, Unit>) 1019), 107));
    }

    public final void LJIIIZ(File file, C2226908hE c2226908hE) {
        boolean z;
        String title1;
        Log.i("SharePhotos", "SharePhotos-> Lighten onCompleted");
        LJII(file);
        C0L8I c0l8i = this.LJIIIZ;
        c0l8i.LIZ = file.getAbsolutePath();
        c0l8i.LIZIZ = LIZJ();
        Pair<Float, Float> pairLIZLLL = LIZLLL();
        Intrinsics.checkNotNullParameter(pairLIZLLL, "<set-?>");
        c0l8i.LIZJ = pairLIZLLL;
        c0l8i.LJFF = LJ();
        if (this.LJ != null) {
            z = true;
        } else {
            z = false;
        }
        c0l8i.LJIIL = z;
        String str = "";
        if (this.LJIIIZ.LJIIL || (title1 = this.LIZIZ.getTitle1()) == null) {
            title1 = "";
        }
        String title2 = this.LIZIZ.getTitle2();
        if (title2 != null) {
            str = title2;
        }
        CanvasNewStyleInputParam canvasNewStyleInputParam = new CanvasNewStyleInputParam(title1, str);
        canvasNewStyleInputParam.setEffectId(this.LIZIZ.getEffectId());
        canvasNewStyleInputParam.setEffectStyleIndex(this.LIZIZ.getEffectStyleIndex());
        LJIIJJI(canvasNewStyleInputParam, new ALambdaS235S0300000_12(this, c2226908hE, canvasNewStyleInputParam, 90));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public PhotosSharePresenter(Context context, ShareImageToStoryModel shareImageToStoryModel, int i, VideoShareToDailyListener listener, C542300L8n c542300L8n, String str, Function1<? super C0L8I, Unit> dataCallback) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(shareImageToStoryModel, "shareImageToStoryModel");
        Intrinsics.checkNotNullParameter(listener, "listener");
        Intrinsics.checkNotNullParameter(dataCallback, "dataCallback");
        this.LIZ = context;
        this.LIZIZ = shareImageToStoryModel;
        this.LIZJ = i;
        this.LIZLLL = listener;
        this.LJ = c542300L8n;
        this.LJFF = str;
        this.LJI = dataCallback;
        this.LJII = new Pair<>(Integer.valueOf(ScreenUtils.getScreenWidth(context)), Integer.valueOf(ScreenUtils.getScreenHeight(context)));
        this.LJIIIIZZ = LazyKt__LazyJVMKt.lazy(AFLambdaS309S0000000_12.get$arr$(485));
        this.LJIIIZ = new C0L8I();
        IExternalService.Companion.loadPlugin().then(new ALambdaS896S0100000_12(this, 1013));
    }
}
