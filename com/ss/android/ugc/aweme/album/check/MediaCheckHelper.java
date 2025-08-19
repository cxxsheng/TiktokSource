package com.ss.android.ugc.aweme.album.check;

import X.C0RLG;
import X.C0RLH;
import X.C1868270ybm;
import X.C2268221DjV;
import X.C515440K3f;
import X.C528980Ki5;
import X.C720260S6z;
import X.InterfaceC501660Jf7;
import X.InterfaceC503160JhX;
import X.InterfaceC528970Ki4;
import X.InterfaceC672920QKx;
import X.InterfaceC672930QKy;
import android.content.Context;
import android.os.Looper;
import android.view.View;
import androidx.lifecycle.LifecycleOwner;
import bolts.Task;
import com.GlobalProxyLancet;
import com.bytedance.creativex.mediaimport.repository.api.MimeType;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.album.check.ExtractMusicVideoLegalChecker;
import com.ss.android.ugc.aweme.album.check.LocalVideoLegalChecker;
import com.ss.android.ugc.aweme.album.check.MediaCheckHelper;
import com.ss.android.ugc.aweme.album.check.XiguaLongVideoLegalChecker;
import com.ss.android.ugc.aweme.album.extra.CutSameVideoImageExtraData;
import com.ss.android.ugc.aweme.album.model.AvAlbumModel;
import com.ss.android.ugc.aweme.album.model.MyMediaModel;
import com.ss.android.ugc.aweme.album.performance.AlbumExecutors;
import com.ss.android.ugc.aweme.album.utils.AlbumExtensionKt;
import com.ss.android.ugc.aweme.album.utils.AvAlbumMobUtilsKt;
import com.ss.android.ugc.aweme.detector.EnableBachScriptDetect;
import com.ss.android.ugc.aweme.detector.ImageDetectorImpl;
import com.ss.android.ugc.aweme.log.ToolsLogBusiness;
import com.ss.android.ugc.aweme.mediachoose.helper.MediaModel;
import com.ss.android.ugc.aweme.shortvideo.util.ToolsLogUtil;
import com.ss.android.ugc.aweme.sticker.EffectSdkExtra;
import com.ss.android.ugc.aweme.sticker.PlDataBean;
import com.ss.android.ugc.aweme.template.ExtensionKt;
import com.ss.android.ugc.aweme.utils.StringExtKt;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.tools.utils.FileAdapterUtils;
import com.ss.android.ugc.tools.utils.FileUtils;
import com.ss.android.vesdk.VEUtils;
import com.ss.ugc.aweme.pixelplastic.ChangeLiveModeResult;
import com.ss.ugc.aweme.pixelplastic.PixelRequireMaterial;
import java.util.HashMap;
import java.util.List;
import java.util.Set;
import java.util.concurrent.Callable;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.collections.SetsKt__SetsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.ALambdaS0S1210100_12;
import kotlin.jvm.internal.ALambdaS188S1100000_12;
import kotlin.jvm.internal.ALambdaS192S1100000_16;
import kotlin.jvm.internal.ALambdaS21S0310000_12;
import kotlin.jvm.internal.ALambdaS3S0400100_12;
import kotlin.jvm.internal.ALambdaS541S0200000_16;
import kotlin.jvm.internal.ALambdaS843S0100000_12;
import kotlin.jvm.internal.ALambdaS847S0100000_16;
import kotlin.jvm.internal.ALambdaS9S0410000_12;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt___RangesKt;

/* loaded from: classes9.dex */
public final class MediaCheckHelper {
    public static final /* synthetic */ int LJFF = 0;
    public final Context LIZ;
    public final AvAlbumModel LIZIZ;
    public final LifecycleOwner LIZJ;
    public final ImageDetectorImpl LIZLLL;
    public InterfaceC501660Jf7 LJ;

    public static void LJII(final Function0 function0, boolean z) {
        if (!z) {
            return;
        }
        if (!Intrinsics.areEqual(Looper.myLooper(), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper())) {
            Task.UI_THREAD_EXECUTOR.execute(new Runnable() { // from class: X.0Jal
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    function0.invoke();
                }
            });
        } else {
            function0.invoke();
        }
    }

    public MediaCheckHelper(Context context, AvAlbumModel avAlbumModel, LifecycleOwner lifecycleOwner) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(avAlbumModel, "avAlbumModel");
        this.LIZ = context;
        this.LIZIZ = avAlbumModel;
        this.LIZJ = lifecycleOwner;
        this.LIZLLL = new ImageDetectorImpl();
    }

    public final void LIZJ(MyMediaModel mediaModel, InterfaceC528970Ki4 listener, boolean z) {
        Intrinsics.checkNotNullParameter(mediaModel, "mediaModel");
        Intrinsics.checkNotNullParameter(listener, "listener");
        final ALambdaS21S0310000_12 aLambdaS21S0310000_12 = new ALambdaS21S0310000_12(this, z, listener, mediaModel, 1);
        FileUtils.LIZIZ(mediaModel.getFileLocalUriPath(), new InterfaceC503160JhX() { // from class: X.0JhW
            @Override // X.InterfaceC503160JhX
            public final void result(Object obj) {
                if (!(obj instanceof Boolean)) {
                    obj = null;
                }
                Boolean bool = Boolean.TRUE;
                if (Intrinsics.areEqual(obj, bool)) {
                    aLambdaS21S0310000_12.invoke(bool);
                } else {
                    aLambdaS21S0310000_12.invoke(Boolean.FALSE);
                }
            }
        });
    }

    public final void LIZIZ(MediaModel mediaModel, Integer num, final boolean z, final Function1 onNotify) {
        int iIntValue;
        Integer numValueOf;
        PixelRequireMaterial pixelRequireMaterial;
        Intrinsics.checkNotNullParameter(mediaModel, "mediaModel");
        Intrinsics.checkNotNullParameter(onNotify, "onNotify");
        final long jCurrentTimeMillis = System.currentTimeMillis();
        final String strLJIILIIL = FileAdapterUtils.LJIILIIL(mediaModel.getFileLocalUriPath(), false);
        Context context = this.LIZ;
        AvAlbumModel avAlbumModel = this.LIZIZ;
        if (AlbumExtensionKt.LJIILJJIL(mediaModel, context, avAlbumModel.L0, avAlbumModel.P0, avAlbumModel.a, 16)) {
            LJII(new ALambdaS847S0100000_16(this, 172), z);
            onNotify.invoke(new C528980Ki5(-1, System.currentTimeMillis() - jCurrentTimeMillis, false, strLJIILIIL));
            return;
        }
        AvAlbumModel avAlbumModel2 = this.LIZIZ;
        Intrinsics.checkNotNullParameter(avAlbumModel2, "avAlbumModel");
        if (avAlbumModel2.F4) {
            if (mediaModel.getWidth() <= 0 || mediaModel.getHeight() <= 0) {
                String fileLocalUriPath = mediaModel.getFileLocalUriPath();
                Intrinsics.checkNotNullExpressionValue(fileLocalUriPath, "getFileLocalUriPath(...)");
                VEUtils.VEVideoFileInfo vEVideoFileInfoLIZIZ = C720260S6z.LIZIZ(fileLocalUriPath);
                if (vEVideoFileInfoLIZIZ != null) {
                    AlbumExtensionKt.LJJ(mediaModel, vEVideoFileInfoLIZIZ);
                }
            }
            if ((mediaModel.getWidth() < mediaModel.getHeight() || mediaModel.getWidth() <= avAlbumModel2.G4 || mediaModel.getHeight() <= avAlbumModel2.H4) && (mediaModel.getWidth() >= mediaModel.getHeight() || mediaModel.getWidth() <= avAlbumModel2.I4 || mediaModel.getHeight() <= avAlbumModel2.J4)) {
                LJII(new ALambdaS541S0200000_16(mediaModel, this, 21), z);
                onNotify.invoke(new C528980Ki5(-1, System.currentTimeMillis() - jCurrentTimeMillis, false, strLJIILIIL));
                return;
            }
        }
        mediaModel.isVideoType();
        if (mediaModel.getFileSize() > 0 && this.LIZIZ.b1 > 0 && mediaModel.getFileSize() > this.LIZIZ.b1 * 1024) {
            LJII(new ALambdaS847S0100000_16(this, 173), z);
            onNotify.invoke(new C528980Ki5(-3, System.currentTimeMillis() - jCurrentTimeMillis, false, strLJIILIIL));
            return;
        }
        if (FileAdapterUtils.LJIIZILJ(mediaModel.getFileLocalUriPath(), false) && mediaModel.getFileSize() > this.LIZIZ.f8568Y) {
            LJII(new ALambdaS847S0100000_16(this, 174), z);
            onNotify.invoke(new C528980Ki5(-4, System.currentTimeMillis() - jCurrentTimeMillis, false, strLJIILIIL));
            return;
        }
        int i = this.LIZIZ.a;
        if (i == 6 || i == 28) {
            String fileLocalUriPath2 = mediaModel.getFileLocalUriPath();
            Intrinsics.checkNotNullExpressionValue(fileLocalUriPath2, "getFileLocalUriPath(...)");
            if (fileLocalUriPath2.length() > 0) {
                Set of = SetsKt__SetsKt.setOf((Object[]) new String[]{MimeType.JPG.getMimeType(), MimeType.JPEG.getMimeType(), MimeType.PNG.getMimeType(), MimeType.GIF.getMimeType(), MimeType.WEBP.getMimeType()});
                String fileLocalUriPath3 = mediaModel.getFileLocalUriPath();
                Intrinsics.checkNotNullExpressionValue(fileLocalUriPath3, "getFileLocalUriPath(...)");
                Intrinsics.checkNotNullExpressionValue(C515440K3f.LIZ(fileLocalUriPath3).toLowerCase(), "toLowerCase(...)");
                if (!of.contains(r1)) {
                    LJII(new ALambdaS847S0100000_16(this, 175), z);
                    onNotify.invoke(new C528980Ki5(-5, System.currentTimeMillis() - jCurrentTimeMillis, false, strLJIILIIL));
                    return;
                }
            }
        }
        if (num != null) {
            iIntValue = num.intValue();
        } else {
            iIntValue = this.LIZIZ.P4;
        }
        Integer numValueOf2 = Integer.valueOf(iIntValue);
        List<PixelRequireMaterial> list = this.LIZIZ.b5;
        if (list != null) {
            numValueOf = Integer.valueOf(list.size() - 1);
        } else {
            numValueOf = null;
        }
        int iIntValue2 = ((Number) RangesKt___RangesKt.coerceIn(numValueOf2, (Integer) 0, numValueOf)).intValue();
        List<PixelRequireMaterial> list2 = this.LIZIZ.b5;
        if (list2 != null && (pixelRequireMaterial = list2.get(iIntValue2)) != null) {
            ToolsLogBusiness.AigcCore aigcCore = ToolsLogBusiness.AigcCore.INSTANCE;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("nextSelectIndex=");
            sb.append(this.LIZIZ.P4);
            sb.append(" index=");
            sb.append(iIntValue2);
            sb.append(",ext=");
            sb.append(pixelRequireMaterial);
            ToolsLogUtil.i(aigcCore, StringBuilderCache.release(sb));
            if (pixelRequireMaterial.getFollowOnlyNeedPic() && pixelRequireMaterial.getNeedPersonPic() && this.LIZJ != null) {
                String fileLocalUriPath4 = mediaModel.getFileLocalUriPath();
                if (fileLocalUriPath4 != null) {
                    C2268221DjV.LIZ().LJJJI().LIZIZ().LIZJ(this.LIZJ, fileLocalUriPath4, new ALambdaS0S1210100_12(onNotify, (Function1<? super C528980Ki5, Unit>) this, (MediaCheckHelper) jCurrentTimeMillis, (long) strLJIILIIL, (String) z, false));
                    return;
                }
                return;
            }
        }
        EffectSdkExtra effectSdkExtra = this.LIZIZ.H1;
        if (effectSdkExtra != null) {
            final AtomicBoolean atomicBoolean = new AtomicBoolean(true);
            String fileLocalUriPath5 = mediaModel.getFileLocalUriPath();
            if (fileLocalUriPath5 != null) {
                if (((Boolean) EnableBachScriptDetect.LIZ.getValue()).booleanValue() && StringExtKt.isNotNullOrEmpty(this.LIZIZ.T1)) {
                    this.LIZLLL.LIZ(this.LIZIZ.T1, new Function3<String, Boolean, String, Unit>() { // from class: com.ss.android.ugc.aweme.album.check.MediaCheckHelper$checkImage$9$1$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        /* JADX WARN: Multi-variable type inference failed */
                        {
                            super(3);
                        }

                        @Override // kotlin.jvm.functions.Function3
                        public /* bridge */ /* synthetic */ Unit invoke(String str, Boolean bool, String str2) {
                            boolean zBooleanValue = bool.booleanValue();
                            String str3 = str2;
                            Intrinsics.checkNotNullParameter(str, "<unused var>");
                            this.this$0.LIZLLL.getClass();
                            C2268221DjV.LIZ().LJJJJZI().fh();
                            if (zBooleanValue) {
                                Function1<C528980Ki5, Unit> function1 = onNotify;
                                this.this$0.getClass();
                                function1.invoke(new C528980Ki5(0, System.currentTimeMillis() - jCurrentTimeMillis, true, strLJIILIIL));
                            } else {
                                MediaCheckHelper mediaCheckHelper = this.this$0;
                                boolean z2 = z;
                                ALambdaS188S1100000_12 aLambdaS188S1100000_12 = new ALambdaS188S1100000_12(str3, mediaCheckHelper, 1);
                                mediaCheckHelper.getClass();
                                MediaCheckHelper.LJII(aLambdaS188S1100000_12, z2);
                                Function1<C528980Ki5, Unit> function12 = onNotify;
                                this.this$0.getClass();
                                function12.invoke(new C528980Ki5(-6, System.currentTimeMillis() - jCurrentTimeMillis, false, strLJIILIIL));
                            }
                            return Unit.INSTANCE;
                        }
                    }, CollectionsKt__CollectionsJVMKt.listOf(fileLocalUriPath5));
                    return;
                } else if (true ^ effectSdkExtra.getPl().getAlg().isEmpty()) {
                    ImageDetectorImpl imageDetectorImpl = this.LIZLLL;
                    Function4<String, String, String, Boolean, Unit> function4 = new Function4<String, String, String, Boolean, Unit>() { // from class: com.ss.android.ugc.aweme.album.check.MediaCheckHelper$checkImage$9$1$2
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(4);
                        }

                        @Override // kotlin.jvm.functions.Function4
                        public /* bridge */ /* synthetic */ Unit invoke(String str, String str2, String str3, Boolean bool) {
                            boolean zBooleanValue = bool.booleanValue();
                            Intrinsics.checkNotNullParameter(str, "<unused var>");
                            Intrinsics.checkNotNullParameter(str2, "<unused var>");
                            Intrinsics.checkNotNullParameter(str3, "<unused var>");
                            atomicBoolean.set(zBooleanValue);
                            return Unit.INSTANCE;
                        }
                    };
                    synchronized (imageDetectorImpl) {
                        PlDataBean pl2 = effectSdkExtra.getPl();
                        imageDetectorImpl.LJ(fileLocalUriPath5, pl2.getAlg(), pl2.getRelation(), function4);
                    }
                }
            }
            if (!atomicBoolean.get()) {
                LJII(new ALambdaS847S0100000_16(this, 176), z);
                onNotify.invoke(new C528980Ki5(-6, System.currentTimeMillis() - jCurrentTimeMillis, false, strLJIILIIL));
                return;
            }
        }
        onNotify.invoke(new C528980Ki5(0, System.currentTimeMillis() - jCurrentTimeMillis, true, strLJIILIIL));
    }

    public static ChangeLiveModeResult LIZ(int i, long j, boolean z, boolean z2, boolean z3) {
        String str;
        String str2;
        if (z2) {
            return new ChangeLiveModeResult(true, null);
        }
        if (!z) {
            if (z3) {
                str2 = "该片段仅支持图片，已自动关闭实况";
            } else {
                str2 = "该片段仅支持静图";
            }
            return new ChangeLiveModeResult(false, str2);
        }
        if (j < i) {
            if (z3) {
                str = "素材时长过短，已自动关闭实况";
            } else {
                str = "素材时长过短，无法开启实况";
            }
            return new ChangeLiveModeResult(false, str);
        }
        return new ChangeLiveModeResult(true, null);
    }

    public final void LJFF(final MyMediaModel mediaModel, final InterfaceC528970Ki4 listener, final InterfaceC672930QKy interfaceC672930QKy, final InterfaceC672920QKx interfaceC672920QKx, final HashMap<String, VEUtils.VEVideoFileInfo> map, final boolean z, final boolean z2) {
        Intrinsics.checkNotNullParameter(mediaModel, "mediaModel");
        Intrinsics.checkNotNullParameter(listener, "listener");
        String str = this.LIZIZ.i;
        if (str == null) {
            str = "";
        }
        final C0RLH c0rlhLIZ = C0RLG.LIZ("action_check_video", str);
        c0rlhLIZ.LIZ(MapsKt__MapsKt.mutableMapOf(TuplesKt.to("album_media_model", mediaModel.toString())));
        final long jCurrentTimeMillis = System.currentTimeMillis();
        C1868270ybm.LIZJ.LJIIIIZZ(c0rlhLIZ);
        Task.call(new Callable() { // from class: X.0Ki2
            @Override // java.util.concurrent.Callable
            public final Object call() {
                InterfaceC501660Jf7 xiguaLongVideoLegalChecker;
                if (!FileUtils.LIZJ(mediaModel.getFileLocalUriPath())) {
                    MediaCheckHelper mediaCheckHelper = this;
                    boolean z3 = z2;
                    MyMediaModel myMediaModel = mediaModel;
                    InterfaceC528970Ki4 interfaceC528970Ki4 = listener;
                    mediaCheckHelper.getClass();
                    MediaCheckHelper.LJII(new ALambdaS843S0100000_12(mediaCheckHelper, 52), z3);
                    AvAlbumMobUtilsKt.LJJIJL(myMediaModel, false);
                    MediaCheckHelper.LJII(new ALambdaS843S0100000_12(interfaceC528970Ki4, 53), true);
                } else {
                    MediaCheckHelper mediaCheckHelper2 = this;
                    Context applicationContext = mediaCheckHelper2.LIZ.getApplicationContext();
                    InterfaceC672920QKx interfaceC672920QKx2 = interfaceC672920QKx;
                    if (!mediaCheckHelper2.LJ(applicationContext, interfaceC672920QKx2, interfaceC672930QKy, mediaModel, new ALambdaS843S0100000_12(interfaceC672920QKx2, 51), z, z2)) {
                        MediaCheckHelper mediaCheckHelper3 = this;
                        ALambdaS843S0100000_12 aLambdaS843S0100000_12 = new ALambdaS843S0100000_12(listener, 49);
                        mediaCheckHelper3.getClass();
                        MediaCheckHelper.LJII(aLambdaS843S0100000_12, true);
                    } else {
                        MediaCheckHelper mediaCheckHelper4 = this;
                        if (mediaCheckHelper4.LJ == null) {
                            int i = mediaCheckHelper4.LIZIZ.a;
                            if (i != 11) {
                                if (i != 12) {
                                    xiguaLongVideoLegalChecker = new LocalVideoLegalChecker(mediaCheckHelper4.LIZ);
                                } else {
                                    xiguaLongVideoLegalChecker = new ExtractMusicVideoLegalChecker();
                                }
                            } else {
                                xiguaLongVideoLegalChecker = new XiguaLongVideoLegalChecker(mediaCheckHelper4.LIZ);
                            }
                            mediaCheckHelper4.LJ = xiguaLongVideoLegalChecker;
                            xiguaLongVideoLegalChecker.LIZ();
                        }
                        MediaCheckHelper mediaCheckHelper5 = this;
                        InterfaceC501660Jf7 interfaceC501660Jf7 = mediaCheckHelper5.LJ;
                        if (interfaceC501660Jf7 != null) {
                            MyMediaModel myMediaModel2 = mediaModel;
                            AvAlbumModel avAlbumModel = mediaCheckHelper5.LIZIZ;
                            interfaceC501660Jf7.LIZIZ(myMediaModel2, avAlbumModel.x1, avAlbumModel.y1, false, map, new ALambdaS3S0400100_12(mediaCheckHelper5, myMediaModel2, c0rlhLIZ, listener, jCurrentTimeMillis, 0), new ALambdaS9S0410000_12(this, mediaModel, z2, c0rlhLIZ, listener, 0));
                        }
                    }
                }
                return Unit.INSTANCE;
            }
        }, AlbumExecutors.LIZ());
    }

    public final boolean LJ(Context context, final InterfaceC672920QKx interfaceC672920QKx, final InterfaceC672930QKy interfaceC672930QKy, MediaModel mediaModel, Function0<CutSameVideoImageExtraData> function0, boolean z, boolean z2) {
        CutSameVideoImageExtraData cutSameVideoImageExtraDataInvoke;
        if (interfaceC672920QKx != null && mediaModel != null && mediaModel.isVideoType()) {
            AvAlbumModel avAlbumModel = this.LIZIZ;
            if ((avAlbumModel.c5 && (ExtensionKt.LJIIIIZZ(avAlbumModel.a) || ExtensionKt.LIZLLL(this.LIZIZ.a))) || (cutSameVideoImageExtraDataInvoke = function0.invoke()) == null) {
                return true;
            }
            if ((ExtensionKt.LJIIIIZZ(this.LIZIZ.a) || ExtensionKt.LIZLLL(this.LIZIZ.a)) && !cutSameVideoImageExtraDataInvoke.d) {
                if (context != null) {
                    LJII(new ALambdaS847S0100000_16(context, 178), z2);
                }
                return false;
            }
            long duration = mediaModel.getDuration();
            long j = cutSameVideoImageExtraDataInvoke.a;
            if (duration >= j) {
                return true;
            }
            if (context == null) {
                return false;
            }
            final String string = context.getString(R.string.__res_0x7f1121b5, Float.valueOf(j / 1000.0f));
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            if (z && !ExtensionKt.LJIIIIZZ(this.LIZIZ.a) && !ExtensionKt.LIZLLL(this.LIZIZ.a)) {
                interfaceC672920QKx.LJIL();
                TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
                QmiHandler.setName2(transmitHandler, "MediaCheckHelper_checkSelectMediaDuration");
                transmitHandler.postDelayed(new Runnable() { // from class: X.0QLL
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        View viewLJ = interfaceC672920QKx.LJ();
                        InterfaceC672930QKy interfaceC672930QKy2 = interfaceC672930QKy;
                        if (interfaceC672930QKy2 != null) {
                            interfaceC672930QKy2.LIZLLL(viewLJ, string);
                        }
                    }
                }, 300L);
                return false;
            }
            LJII(new ALambdaS192S1100000_16(context, string, 0), z2);
            return false;
        }
        return true;
    }

    /* JADX WARN: Code restructure failed: missing block: B:97:0x0056, code lost:
    
        if (r1 != r2) goto L13;
     */
    /* JADX WARN: Removed duplicated region for block: B:15:0x005c  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x00b4  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x0137  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x013a  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x01bc  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x01c6  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x0215  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x021a  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x0259 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:92:0x025a  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:29:0x008a -> B:85:0x0213). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:31:0x0090 -> B:85:0x0213). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:82:0x0209 -> B:85:0x0213). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object LIZLLL(com.ss.android.ugc.aweme.album.importpipeline.Tarot r24, com.ss.android.ugc.aweme.album.importpipeline.TarotV2 r25, X.InterfaceC672920QKx r26, java.util.List<? extends com.ss.android.ugc.aweme.mediachoose.helper.MediaModel> r27, java.util.List<com.ss.android.ugc.aweme.album.extra.CutSameVideoImageExtraData> r28, int r29, int r30, kotlin.coroutines.Continuation<? super X.C0QWA> r31) {
        /*
            Method dump skipped, instructions count: 623
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.album.check.MediaCheckHelper.LIZLLL(com.ss.android.ugc.aweme.album.importpipeline.Tarot, com.ss.android.ugc.aweme.album.importpipeline.TarotV2, X.0QKx, java.util.List, java.util.List, int, int, kotlin.coroutines.Continuation):java.lang.Object");
    }
}
