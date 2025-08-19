package kotlin.jvm.internal;

import X.AbstractC2354141Gyn;
import X.C1HPO;
import X.C1HPP;
import X.C2337721GVz;
import X.C2353921GyR;
import X.C2353931GyS;
import X.C2353941GyT;
import X.C2353961GyV;
import X.C2353991GyY;
import X.C2354091Gyi;
import X.C2354121Gyl;
import X.C2354131Gym;
import Y.AConsumerS137S0100000_50;
import Y.AFunctionS481S0100000_50;
import android.animation.TimeInterpolator;
import android.view.View;
import android.view.animation.Interpolator;
import androidx.core.view.MotionEventCompat;
import com.bytedance.android.ec.core.toolbox.rxanimation.RxViewAnimationExtensionKt;
import com.bytedance.android.monitorV2.lynx.LynxViewMonitor;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.im.core.model.Message;
import com.ss.android.ugc.aweme.im.sdk.media.process.livePhoto.LivePhotoPermissionCheckProcess;
import com.ss.android.ugc.aweme.im.sdk.media.process.video.VideoPermissionCheckProcess;
import com.ss.android.ugc.aweme.im.service.utils.IMLog2;
import com.ss.android.ugc.aweme.im.service.utils.IMModuleTag;
import com.ss.android.ugc.aweme.services.publish.AnchorTransData;
import com.ss.android.ugc.aweme.shortvideo.experiment.AnchorsPermissionCheckTimeoutExperiment;
import com.ss.android.ugc.aweme.shortvideo.ui.common.utils.AnchorPermissionChecker;
import com.ss.android.ugc.aweme.utils.AnchorChecker;
import com.ss.android.ugc.aweme.utils.NetworkUtils;
import io.reactivex.Single;
import io.reactivex.SingleEmitter;
import io.reactivex.SingleOnSubscribe;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import io.reactivex.schedulers.Schedulers;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import kotlin.Lazy;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;

/* loaded from: classes48.dex */
public class ALambdaS167S0400000_51 extends Lambda implements Function0 {
    public final int $t;
    public Object l0;
    public Object l1;
    public Object l2;
    public Object l3;

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Object invoke() {
        switch (this.$t) {
            case 0:
                return invoke$0(this);
            case 1:
                return invoke$1(this);
            case 2:
                return invoke$2(this);
            case 3:
                return invoke$3(this);
            case 4:
                return invoke$4(this);
            case 5:
                return invoke$5(this);
            case 6:
                return invoke$6(this);
            case 7:
                return invoke$7(this);
            case 8:
                return invoke$8(this);
            case 9:
                return invoke$9(this);
            case 10:
                return invoke$10(this);
            case 11:
                return invoke$11(this);
            case 12:
                return invoke$12(this);
            case 13:
                return invoke$13(this);
            case 14:
                return invoke$14(this);
            case 15:
                return invoke$15(this);
            case 16:
                return invoke$16(this);
            case MotionEventCompat.AXIS_LTRIGGER /* 17 */:
                return invoke$17(this);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS167S0400000_51 aLambdaS167S0400000_51) {
        View view = (View) aLambdaS167S0400000_51.l3;
        Integer num = (Integer) aLambdaS167S0400000_51.l0;
        Intrinsics.checkNotNull(num);
        return RxViewAnimationExtensionKt.heightToCompletable(view, num.intValue(), (Long) aLambdaS167S0400000_51.l1, (Interpolator) aLambdaS167S0400000_51.l2);
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS167S0400000_51 aLambdaS167S0400000_51) {
        View view = (View) aLambdaS167S0400000_51.l3;
        Float f = (Float) aLambdaS167S0400000_51.l0;
        Intrinsics.checkNotNull(f);
        return RxViewAnimationExtensionKt.rotation(view, f.floatValue(), (Long) aLambdaS167S0400000_51.l1, (TimeInterpolator) aLambdaS167S0400000_51.l2, null, false);
    }

    public static /* bridge */ /* synthetic */ Object invoke$10(ALambdaS167S0400000_51 aLambdaS167S0400000_51) {
        View view = (View) aLambdaS167S0400000_51.l3;
        Float f = (Float) aLambdaS167S0400000_51.l0;
        Intrinsics.checkNotNull(f);
        return RxViewAnimationExtensionKt.y(view, f.floatValue(), (Long) aLambdaS167S0400000_51.l1, (TimeInterpolator) aLambdaS167S0400000_51.l2, null, false);
    }

    public static /* bridge */ /* synthetic */ Object invoke$11(ALambdaS167S0400000_51 aLambdaS167S0400000_51) {
        View view = (View) aLambdaS167S0400000_51.l3;
        Float f = (Float) aLambdaS167S0400000_51.l0;
        Intrinsics.checkNotNull(f);
        return RxViewAnimationExtensionKt.z(view, f.floatValue(), (Long) aLambdaS167S0400000_51.l1, (TimeInterpolator) aLambdaS167S0400000_51.l2, null, false);
    }

    public static /* bridge */ /* synthetic */ Object invoke$13(ALambdaS167S0400000_51 aLambdaS167S0400000_51) {
        LivePhotoPermissionCheckProcess livePhotoPermissionCheckProcess = (LivePhotoPermissionCheckProcess) aLambdaS167S0400000_51.l3;
        C2353941GyT c2353941GyT = (C2353941GyT) aLambdaS167S0400000_51.l0;
        livePhotoPermissionCheckProcess.LIZ(c2353941GyT, new ALambdaS273S0300000_51(c2353941GyT, (C2353941GyT) aLambdaS167S0400000_51.l1, (Function0<Unit>) aLambdaS167S0400000_51.l2, (Function1<? super C2354121Gyl, Unit>) 9));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$14(ALambdaS167S0400000_51 aLambdaS167S0400000_51) {
        VideoPermissionCheckProcess videoPermissionCheckProcess = (VideoPermissionCheckProcess) aLambdaS167S0400000_51.l1;
        C2353921GyR c2353921GyR = (C2353921GyR) aLambdaS167S0400000_51.l2;
        videoPermissionCheckProcess.LIZ(c2353921GyR, new ALambdaS273S0300000_51(c2353921GyR, (C2353921GyR) aLambdaS167S0400000_51.l0, (Function0<Unit>) aLambdaS167S0400000_51.l3, (Function1<? super Pair<C2354131Gym, ? extends Map<String, String>>, Unit>) 10));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS167S0400000_51 aLambdaS167S0400000_51) {
        View view = (View) aLambdaS167S0400000_51.l3;
        Float f = (Float) aLambdaS167S0400000_51.l0;
        Intrinsics.checkNotNull(f);
        return RxViewAnimationExtensionKt.rotationX(view, f.floatValue(), (Long) aLambdaS167S0400000_51.l1, (TimeInterpolator) aLambdaS167S0400000_51.l2, null, false);
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS167S0400000_51 aLambdaS167S0400000_51) {
        View view = (View) aLambdaS167S0400000_51.l3;
        Float f = (Float) aLambdaS167S0400000_51.l0;
        Intrinsics.checkNotNull(f);
        return RxViewAnimationExtensionKt.rotationY(view, f.floatValue(), (Long) aLambdaS167S0400000_51.l1, (TimeInterpolator) aLambdaS167S0400000_51.l2, null, false);
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(ALambdaS167S0400000_51 aLambdaS167S0400000_51) {
        View view = (View) aLambdaS167S0400000_51.l3;
        Float f = (Float) aLambdaS167S0400000_51.l0;
        Intrinsics.checkNotNull(f);
        return RxViewAnimationExtensionKt.scaleX(view, f.floatValue(), (Long) aLambdaS167S0400000_51.l1, (TimeInterpolator) aLambdaS167S0400000_51.l2, null, false);
    }

    public static /* bridge */ /* synthetic */ Object invoke$5(ALambdaS167S0400000_51 aLambdaS167S0400000_51) {
        View view = (View) aLambdaS167S0400000_51.l3;
        Float f = (Float) aLambdaS167S0400000_51.l0;
        Intrinsics.checkNotNull(f);
        return RxViewAnimationExtensionKt.scaleY(view, f.floatValue(), (Long) aLambdaS167S0400000_51.l1, (TimeInterpolator) aLambdaS167S0400000_51.l2, null, false);
    }

    public static /* bridge */ /* synthetic */ Object invoke$6(ALambdaS167S0400000_51 aLambdaS167S0400000_51) {
        View view = (View) aLambdaS167S0400000_51.l3;
        Float f = (Float) aLambdaS167S0400000_51.l0;
        Intrinsics.checkNotNull(f);
        return RxViewAnimationExtensionKt.translationX(view, f.floatValue(), (Long) aLambdaS167S0400000_51.l1, (TimeInterpolator) aLambdaS167S0400000_51.l2, null, false);
    }

    public static /* bridge */ /* synthetic */ Object invoke$7(ALambdaS167S0400000_51 aLambdaS167S0400000_51) {
        View view = (View) aLambdaS167S0400000_51.l3;
        Float f = (Float) aLambdaS167S0400000_51.l0;
        Intrinsics.checkNotNull(f);
        return RxViewAnimationExtensionKt.translationY(view, f.floatValue(), (Long) aLambdaS167S0400000_51.l1, (TimeInterpolator) aLambdaS167S0400000_51.l2, null, false);
    }

    public static /* bridge */ /* synthetic */ Object invoke$8(ALambdaS167S0400000_51 aLambdaS167S0400000_51) {
        View view = (View) aLambdaS167S0400000_51.l3;
        Integer num = (Integer) aLambdaS167S0400000_51.l0;
        Intrinsics.checkNotNull(num);
        return RxViewAnimationExtensionKt.widthToCompletable(view, num.intValue(), (Long) aLambdaS167S0400000_51.l1, (Interpolator) aLambdaS167S0400000_51.l2);
    }

    public static /* bridge */ /* synthetic */ Object invoke$9(ALambdaS167S0400000_51 aLambdaS167S0400000_51) {
        View view = (View) aLambdaS167S0400000_51.l3;
        Float f = (Float) aLambdaS167S0400000_51.l0;
        Intrinsics.checkNotNull(f);
        return RxViewAnimationExtensionKt.x(view, f.floatValue(), (Long) aLambdaS167S0400000_51.l1, (TimeInterpolator) aLambdaS167S0400000_51.l2, null, false);
    }

    public static /* bridge */ /* synthetic */ Object invoke$12(ALambdaS167S0400000_51 aLambdaS167S0400000_51) {
        int i = ((C2337721GVz) aLambdaS167S0400000_51.l2).LIZIZ / 100;
        if (i == LynxViewMonitor.Companion.ErrorCodeCategory.JSError.getMainNum()) {
            ((Ref.ObjectRef) aLambdaS167S0400000_51.l1).element = "js_exception";
            ((Ref.IntRef) aLambdaS167S0400000_51.l0).element = 201;
        } else if (i == LynxViewMonitor.Companion.ErrorCodeCategory.LepusError.getMainNum()) {
            ((Ref.ObjectRef) aLambdaS167S0400000_51.l1).element = "js_exception";
            ((Ref.IntRef) aLambdaS167S0400000_51.l0).element = 1101;
        } else if (i == LynxViewMonitor.Companion.ErrorCodeCategory.StaticError.getMainNum()) {
            ((Ref.ObjectRef) aLambdaS167S0400000_51.l1).element = "static";
        } else {
            ((Function0) aLambdaS167S0400000_51.l3).invoke();
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$15(ALambdaS167S0400000_51 aLambdaS167S0400000_51) {
        String uuid = null;
        IMLog2.LJIIJ(IMModuleTag.IM_MEDIA, " LivePhotoMediaDownloadProcess picProcessChain start", null);
        C2353961GyV c2353961GyV = (C2353961GyV) aLambdaS167S0400000_51.l3;
        C2353941GyT c2353941GyT = (C2353941GyT) aLambdaS167S0400000_51.l0;
        ALambdaS125S0400000_51 aLambdaS125S0400000_51 = new ALambdaS125S0400000_51((Ref.BooleanRef) aLambdaS167S0400000_51.l1, (Ref.BooleanRef) c2353961GyV, (C2353961GyV) aLambdaS167S0400000_51.l2, (Function1<? super C2354121Gyl, Unit>) c2353941GyT, (C2353941GyT) 5);
        c2353961GyV.getClass();
        C2353931GyS c2353931GyS = new C2353931GyS();
        Message message = c2353941GyT.LIZLLL;
        if (message != null) {
            uuid = message.getUuid();
        }
        c2353931GyS.LIZ = uuid;
        c2353931GyS.LIZLLL = c2353941GyT.LIZLLL;
        c2353931GyS.LJ = "save_live_photo_to_album";
        c2353931GyS.LJFF = "live_photo";
        Pair pairLIZ = C2354091Gyi.LIZ();
        AbstractC2354141Gyn abstractC2354141Gyn = (AbstractC2354141Gyn) pairLIZ.getFirst();
        AbstractC2354141Gyn abstractC2354141Gyn2 = (AbstractC2354141Gyn) pairLIZ.getSecond();
        C2353991GyY c2353991GyY = new C2353991GyY();
        abstractC2354141Gyn2.getClass();
        abstractC2354141Gyn2.LIZIZ = c2353991GyY;
        abstractC2354141Gyn.LIZ(c2353931GyS, new ALambdaS896S0100000_12((Function1) aLambdaS125S0400000_51, (Function1<? super Long, Unit>) 437));
        return Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:31:0x0098  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$16(kotlin.jvm.internal.ALambdaS167S0400000_51 r10) {
        /*
            com.ss.android.ugc.aweme.im.service.utils.IMModuleTag r1 = com.ss.android.ugc.aweme.im.service.utils.IMModuleTag.IM_MEDIA
            java.lang.String r0 = " LivePhotoMediaDownloadProcess videoProcessChain start"
            r2 = 0
            com.ss.android.ugc.aweme.im.service.utils.IMLog2.LJIIJ(r1, r0, r2)
            java.lang.Object r7 = r10.l3
            X.1GyV r7 = (X.C2353961GyV) r7
            java.lang.Object r9 = r10.l0
            X.1GyT r9 = (X.C2353941GyT) r9
            kotlin.jvm.internal.ALambdaS125S0400000_51 r5 = new kotlin.jvm.internal.ALambdaS125S0400000_51
            java.lang.Object r6 = r10.l1
            kotlin.jvm.internal.Ref$BooleanRef r6 = (kotlin.jvm.internal.Ref.BooleanRef) r6
            java.lang.Object r8 = r10.l2
            kotlin.jvm.functions.Function1 r8 = (kotlin.jvm.functions.Function1) r8
            r10 = 6
            r5.<init>(r6, r7, r8, r9, r10)
            r7.getClass()
            com.bytedance.im.core.model.Message r4 = r9.LIZLLL
            if (r4 == 0) goto L98
            java.lang.Object r3 = r4.getContentObj()
            r1 = 1
            if (r3 != 0) goto L36
            com.ss.android.ugc.aweme.im.internal.IChatRoomService r0 = X.C1754270vdu.LIZIZ()
            com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent r3 = r0.LJLIL(r4, r1)
            if (r3 == 0) goto L3b
        L36:
            boolean r0 = r3 instanceof com.ss.android.ugc.aweme.im.sdk.chat.model.StoryPictureContent
            if (r0 != 0) goto L3b
            r3 = r2
        L3b:
            com.ss.android.ugc.aweme.im.sdk.chat.model.StoryPictureContent r3 = (com.ss.android.ugc.aweme.im.sdk.chat.model.StoryPictureContent) r3
            if (r3 == 0) goto L98
            com.ss.android.ugc.aweme.im.sdk.chat.model.EncryptedVideoContent r1 = r3.getLivePhotoVideo()
        L43:
            X.1GyR r3 = new X.1GyR
            r3.<init>()
            if (r1 == 0) goto L96
            java.lang.String r0 = r1.getSecretKey()
        L4e:
            r3.LIZ = r0
            if (r1 == 0) goto L94
            java.lang.String r0 = r1.getTosKey()
        L56:
            r3.LJIIIIZZ = r0
            if (r1 == 0) goto L92
            java.lang.String r0 = r1.getSecretKey()
        L5e:
            r3.LJII = r0
            com.bytedance.im.core.model.Message r0 = r3.LIZLLL
            r3.LIZLLL = r0
            java.lang.String r0 = "save_live_photo_to_album"
            r3.LJ = r0
            java.lang.String r0 = "live_photo"
            r3.LJFF = r0
            X.1GiS r1 = new X.1GiS
            r1.<init>()
            X.1GMQ r0 = r9.LJIIJ
            if (r0 == 0) goto L77
            X.1GAP r2 = r0.LIZLLL
        L77:
            r1.LIZLLL = r2
            r3.LJIILIIL = r1
            kotlin.Pair r0 = X.C2354091Gyi.LIZIZ()
            java.lang.Object r2 = r0.getFirst()
            X.1Gyn r2 = (X.AbstractC2354141Gyn) r2
            kotlin.jvm.internal.ALambdaS896S0100000_12 r1 = new kotlin.jvm.internal.ALambdaS896S0100000_12
            r0 = 438(0x1b6, float:6.14E-43)
            r1.<init>(r5, r0)
            r2.LIZ(r3, r1)
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        L92:
            r0 = r2
            goto L5e
        L94:
            r0 = r2
            goto L56
        L96:
            r0 = r2
            goto L4e
        L98:
            r1 = r2
            goto L43
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS167S0400000_51.invoke$16(kotlin.jvm.internal.ALambdaS167S0400000_51):java.lang.Object");
    }

    public static /* bridge */ /* synthetic */ Object invoke$17(ALambdaS167S0400000_51 aLambdaS167S0400000_51) {
        int i;
        ((AnchorPermissionChecker) aLambdaS167S0400000_51.l3).cancelNowCheck();
        if (((AnchorTransData) aLambdaS167S0400000_51.l2).getDontCheckPermission()) {
            ((AnchorPermissionChecker) aLambdaS167S0400000_51.l3).LIZJ(new AnchorChecker.CheckState.Success((AnchorTransData) aLambdaS167S0400000_51.l2), (AnchorChecker.OnCheckStateListener) aLambdaS167S0400000_51.l1);
        } else {
            ((AnchorPermissionChecker) aLambdaS167S0400000_51.l3).LIZJ(new AnchorChecker.CheckState.Checking((AnchorTransData) aLambdaS167S0400000_51.l2), (AnchorChecker.OnCheckStateListener) aLambdaS167S0400000_51.l1);
            C1HPP c1hpp = ((AnchorPermissionChecker) aLambdaS167S0400000_51.l3).LJFF;
            synchronized (c1hpp) {
                int i2 = c1hpp.LIZ;
                if (i2 >= 10000) {
                    c1hpp.LIZ = -10000;
                } else {
                    c1hpp.LIZ = i2 + 1;
                }
                i = c1hpp.LIZ;
            }
            Single singleFlatMap = Single.create(new SingleOnSubscribe() { // from class: X.0GD4
                @Override // io.reactivex.SingleOnSubscribe
                public final void subscribe(SingleEmitter<Unit> it) {
                    Intrinsics.checkNotNullParameter(it, "it");
                    if (!NetworkUtils.isNetworkAvailable(AppContextManager.INSTANCE.getApplicationContext())) {
                        it.onError(new IllegalStateException("net work error!"));
                    }
                    it.onSuccess(Unit.INSTANCE);
                }
            }).map(new AFunctionS481S0100000_50(new ALambdaS241S0300000_18((AnchorPermissionChecker) aLambdaS167S0400000_51.l3, (AnchorTransData) aLambdaS167S0400000_51.l2, (AnchorChecker.ExtraData) aLambdaS167S0400000_51.l0, 51), 5)).flatMap(new AFunctionS481S0100000_50(new ALambdaS902S0100000_18((AnchorPermissionChecker) aLambdaS167S0400000_51.l3, 369), 5));
            Lazy lazy = AnchorsPermissionCheckTimeoutExperiment.LIZ;
            Disposable disposableSubscribe = singleFlatMap.timeout(((Number) AnchorsPermissionCheckTimeoutExperiment.LIZ.getValue()).longValue(), TimeUnit.SECONDS).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS137S0100000_50((Function1) new ALambdaS54S0301000_51((AnchorPermissionChecker) aLambdaS167S0400000_51.l3, i, (AnchorTransData) aLambdaS167S0400000_51.l2, (AnchorChecker.OnCheckStateListener) aLambdaS167S0400000_51.l1, 1), 44), new AConsumerS137S0100000_50((Function1) new ALambdaS54S0301000_51((AnchorPermissionChecker) aLambdaS167S0400000_51.l3, i, (AnchorTransData) aLambdaS167S0400000_51.l2, (AnchorChecker.OnCheckStateListener) aLambdaS167S0400000_51.l1, 2), 44));
            Intrinsics.checkNotNullExpressionValue(disposableSubscribe, "subscribe(...)");
            ((AnchorPermissionChecker) aLambdaS167S0400000_51.l3).LJ = new C1HPO((AnchorTransData) aLambdaS167S0400000_51.l2, (AnchorChecker.OnCheckStateListener) aLambdaS167S0400000_51.l1, disposableSubscribe);
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS167S0400000_51(LivePhotoPermissionCheckProcess livePhotoPermissionCheckProcess, LivePhotoPermissionCheckProcess livePhotoPermissionCheckProcess2, C2353941GyT c2353941GyT, Function0<Unit> function0, Function1<? super C2354121Gyl, Unit> function1) {
        super(0);
        this.$t = function1;
        this.l3 = livePhotoPermissionCheckProcess;
        this.l0 = livePhotoPermissionCheckProcess2;
        this.l1 = c2353941GyT;
        this.l2 = function0;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS167S0400000_51(AnchorPermissionChecker anchorPermissionChecker, AnchorTransData anchorTransData, AnchorChecker.OnCheckStateListener onCheckStateListener, AnchorChecker.ExtraData extraData, int i) {
        super(0);
        this.$t = i;
        this.l3 = anchorPermissionChecker;
        this.l2 = anchorTransData;
        this.l1 = onCheckStateListener;
        this.l0 = extraData;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS167S0400000_51(C2353961GyV c2353961GyV, C2353961GyV c2353961GyV2, C2353941GyT c2353941GyT, Ref.BooleanRef booleanRef, Function1<? super C2354121Gyl, Unit> function1) {
        super(0);
        this.$t = function1;
        this.l3 = c2353961GyV;
        this.l0 = c2353961GyV2;
        this.l1 = c2353941GyT;
        this.l2 = booleanRef;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS167S0400000_51(C2337721GVz c2337721GVz, C2337721GVz c2337721GVz2, Ref.ObjectRef<String> objectRef, Ref.IntRef intRef, Function0<Unit> function0) {
        super(0);
        this.$t = function0;
        this.l2 = c2337721GVz;
        this.l1 = c2337721GVz2;
        this.l0 = objectRef;
        this.l3 = intRef;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS167S0400000_51(View view, Float f, Long l, TimeInterpolator timeInterpolator, int i) {
        super(0);
        this.$t = i;
        this.l3 = view;
        this.l0 = f;
        this.l1 = l;
        this.l2 = timeInterpolator;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS167S0400000_51(VideoPermissionCheckProcess videoPermissionCheckProcess, VideoPermissionCheckProcess videoPermissionCheckProcess2, C2353921GyR c2353921GyR, Function0<Unit> function0, Function1<? super Pair<C2354131Gym, ? extends Map<String, String>>, Unit> function1) {
        super(0);
        this.$t = function1;
        this.l1 = videoPermissionCheckProcess;
        this.l2 = videoPermissionCheckProcess2;
        this.l0 = c2353921GyR;
        this.l3 = function0;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS167S0400000_51(View view, Integer num, Long l, Interpolator interpolator, int i) {
        super(0);
        this.$t = i;
        this.l3 = view;
        this.l0 = num;
        this.l1 = l;
        this.l2 = interpolator;
    }
}
