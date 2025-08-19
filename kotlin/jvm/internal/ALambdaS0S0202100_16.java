package kotlin.jvm.internal;

import X.C0ROO;
import X.C1759690vme;
import X.InterfaceC1756390vhK;
import X.InterfaceC705870Rfi;
import X.InterfaceC705880Rfj;
import android.graphics.Bitmap;
import com.GlobalProxyLancet;
import com.bytedance.creativex.camerakit.camera.session.impls.BaseCameraCaptureSession;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ttve.model.VEFrame;
import com.ss.android.ugc.aweme.album.model.AvAlbumModel;
import com.ss.android.ugc.aweme.album.performance.ImageThumbnailMob;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import com.ss.android.ugc.tools.CukaieManifest;
import com.ss.android.vesdk.VEGetFrameSettings;
import com.ss.android.vesdk.VESize;
import com.xiaomi.mipush.sdk.PushMessageHelper;
import io.reactivex.ObservableEmitter;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes9.dex */
public class ALambdaS0S0202100_16 extends Lambda implements Function1 {
    public final int $t;
    public int i2;
    public int i3;
    public long j4;
    public Object l0;
    public Object l1;

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        switch (this.$t) {
            case 0:
                return invoke$0(this, obj);
            case 1:
                return invoke$1(this, obj);
            case 2:
                return invoke$2(this, obj);
            case 3:
                return invoke$3(this, obj);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS0S0202100_16 aLambdaS0S0202100_16, Object obj) {
        C1759690vme builder = (C1759690vme) obj;
        Intrinsics.checkNotNullParameter(builder, "builder");
        VESize vESize = new VESize(aLambdaS0S0202100_16.i3, aLambdaS0S0202100_16.i2);
        VEGetFrameSettings vEGetFrameSettings = builder.LIZ;
        vEGetFrameSettings.LIZIZ = vESize;
        vEGetFrameSettings.LJ = VEGetFrameSettings.VEGetFrameEffectType.FULL_EFFECT;
        final BaseCameraCaptureSession baseCameraCaptureSession = (BaseCameraCaptureSession) aLambdaS0S0202100_16.l1;
        final long j = aLambdaS0S0202100_16.j4;
        final ObservableEmitter observableEmitter = (ObservableEmitter) aLambdaS0S0202100_16.l0;
        final int i = aLambdaS0S0202100_16.i3;
        final int i2 = aLambdaS0S0202100_16.i2;
        vEGetFrameSettings.LJII = new InterfaceC1756390vhK() { // from class: X.0Rdc
            @Override // X.InterfaceC1756390vhK
            public final void LIZ(VEFrame vEFrame, int i3) {
                Bitmap bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap;
                InterfaceC699930RQu interfaceC699930RQuLJFF = CukaieManifest.LJFF();
                StringBuilder sb = StringBuilderCache.get();
                sb.append(baseCameraCaptureSession.LJIILLIIL);
                sb.append(" => shotScreenAndBlur, shotScreen getFrameCallback2 cost:");
                sb.append(System.currentTimeMillis() - j);
                interfaceC699930RQuLJFF.i(StringBuilderCache.release(sb));
                if (vEFrame == null || (bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap = vEFrame.toBitmap()) == null) {
                    bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap(i, i2, Bitmap.Config.ARGB_8888);
                    Intrinsics.checkNotNullExpressionValue(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap, "createBitmap(...)");
                }
                observableEmitter.onNext(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap);
                observableEmitter.onComplete();
            }

            @Override // X.InterfaceC1756390vhK
            public final void onResult(int[] iArr, int i3, int i4) {
                Bitmap bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap;
                InterfaceC699930RQu interfaceC699930RQuLJFF = CukaieManifest.LJFF();
                StringBuilder sb = StringBuilderCache.get();
                sb.append(baseCameraCaptureSession.LJIILLIIL);
                sb.append(" => shotScreenAndBlur, shotScreen getFrameCallback cost:");
                sb.append(System.currentTimeMillis() - j);
                interfaceC699930RQuLJFF.i(StringBuilderCache.release(sb));
                if (iArr != null && iArr.length != 0) {
                    bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap(iArr, i3, i4, Bitmap.Config.ARGB_8888);
                } else {
                    bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap(i3, i4, Bitmap.Config.ARGB_8888);
                }
                Intrinsics.checkNotNull(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap);
                observableEmitter.onNext(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap);
                observableEmitter.onComplete();
            }
        };
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS0S0202100_16 aLambdaS0S0202100_16, Object obj) {
        InterfaceC705880Rfj multiMonitor = (InterfaceC705880Rfj) obj;
        Intrinsics.checkNotNullParameter(multiMonitor, "$this$multiMonitor");
        multiMonitor.LIZIZ("tool_perf_record_open_prop_slide_panel", new ALambdaS3S0102100_16((C0ROO) aLambdaS0S0202100_16.l1, aLambdaS0S0202100_16.i2, aLambdaS0S0202100_16.i3, aLambdaS0S0202100_16.j4, 0));
        multiMonitor.LIZIZ("tool_perf_record_apply_slide_panel_prop", new ALambdaS0S0202100_16((C0ROO) aLambdaS0S0202100_16.l1, (Effect) aLambdaS0S0202100_16.l0, aLambdaS0S0202100_16.i2, aLambdaS0S0202100_16.i3, aLambdaS0S0202100_16.j4, 2));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS0S0202100_16 aLambdaS0S0202100_16, Object obj) {
        String str;
        String str2;
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        long j = aLambdaS0S0202100_16.j4;
        ((ImageThumbnailMob) aLambdaS0S0202100_16.l1).getClass();
        creativeMobEvent.appendParam("duration", j - ImageThumbnailMob.LIZLLL);
        creativeMobEvent.appendParam("local_media_type", aLambdaS0S0202100_16.i2);
        ((ImageThumbnailMob) aLambdaS0S0202100_16.l1).getClass();
        boolean z = false;
        if (ImageThumbnailMob.LJFF) {
            ImageThumbnailMob.LJFF = false;
            z = true;
        }
        creativeMobEvent.appendParam("cold_start", Boolean.valueOf(z));
        creativeMobEvent.appendParam("size", aLambdaS0S0202100_16.i3);
        AvAlbumModel avAlbumModel = (AvAlbumModel) aLambdaS0S0202100_16.l0;
        Integer numValueOf = null;
        if (avAlbumModel != null) {
            str = avAlbumModel.d;
        } else {
            str = null;
        }
        creativeMobEvent.appendParam("enter_from", str);
        AvAlbumModel avAlbumModel2 = (AvAlbumModel) aLambdaS0S0202100_16.l0;
        if (avAlbumModel2 != null) {
            str2 = avAlbumModel2.c;
        } else {
            str2 = null;
        }
        creativeMobEvent.appendParam("shoot_way", str2);
        AvAlbumModel avAlbumModel3 = (AvAlbumModel) aLambdaS0S0202100_16.l0;
        if (avAlbumModel3 != null) {
            numValueOf = Integer.valueOf(avAlbumModel3.a);
        }
        creativeMobEvent.appendParam("choose_scene", numValueOf);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS0S0202100_16 aLambdaS0S0202100_16, Object obj) {
        long taskStartWaitDuration;
        InterfaceC705870Rfi monitor = (InterfaceC705870Rfi) obj;
        Intrinsics.checkNotNullParameter(monitor, "$this$monitor");
        monitor.param("hit_cache", ((C0ROO) aLambdaS0S0202100_16.l1).LIZLLL);
        Effect effect = (Effect) aLambdaS0S0202100_16.l0;
        if (effect != null) {
            taskStartWaitDuration = effect.getTaskStartWaitDuration();
        } else {
            taskStartWaitDuration = -1;
        }
        monitor.param("download_wait_dur", taskStartWaitDuration);
        monitor.param(PushMessageHelper.MESSAGE_TYPE, aLambdaS0S0202100_16.i2);
        int i = aLambdaS0S0202100_16.i3;
        if (i != 0) {
            if (i != 1) {
                if (i == 2) {
                    monitor.LIZIZ("apply_failed", "apply");
                }
            } else {
                monitor.LIZIZ("download_failed", "download");
            }
        } else {
            monitor.step("apply_finish", Long.valueOf(aLambdaS0S0202100_16.j4));
            monitor.finish();
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS0S0202100_16(C0ROO c0roo, int i, int i2, long j, Effect effect, int i3) {
        super(1);
        this.$t = i3;
        this.l1 = c0roo;
        this.i2 = i;
        this.i3 = i2;
        this.j4 = j;
        this.l0 = effect;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS0S0202100_16(C0ROO c0roo, Effect effect, int i, int i2, long j, int i3) {
        super(1);
        this.$t = i3;
        this.l1 = c0roo;
        this.l0 = effect;
        this.i2 = i;
        this.i3 = i2;
        this.j4 = j;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS0S0202100_16(long j, ImageThumbnailMob imageThumbnailMob, int i, int i2, AvAlbumModel avAlbumModel, int i3) {
        super(1);
        this.$t = i3;
        this.j4 = j;
        this.l1 = imageThumbnailMob;
        this.i2 = i;
        this.i3 = i2;
        this.l0 = avAlbumModel;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Not initialized variable reg: 8, insn: 0x000b: IPUT (r8 I:java.lang.Object), (r1 I:kotlin.jvm.internal.ALambdaS0S0202100_16) (LINE:101056523) kotlin.jvm.internal.ALambdaS0S0202100_16.l0 java.lang.Object, block:B:2:0x0000 */
    public ALambdaS0S0202100_16(int i, int i2, int i3, BaseCameraCaptureSession<KEY> baseCameraCaptureSession, long j, ObservableEmitter<Bitmap> observableEmitter) {
        Object obj;
        super(1);
        this.$t = observableEmitter;
        this.i3 = i;
        this.i2 = i2;
        this.l1 = i3;
        this.j4 = baseCameraCaptureSession;
        this.l0 = obj;
    }
}
