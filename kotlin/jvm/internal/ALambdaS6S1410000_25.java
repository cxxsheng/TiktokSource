package kotlin.jvm.internal;

import X.C1126450fJI;
import X.C1127330fKi;
import X.C1129690fOW;
import X.C1129790fOg;
import X.C1132830fTa;
import X.C1132990fTq;
import X.C1134100fVd;
import X.C1771850w6G;
import X.InterfaceC1126420fJF;
import X.InterfaceC1126510fJO;
import X.InterfaceC1128660fMr;
import X.InterfaceC1132230fSc;
import X.InterfaceC1133320fUN;
import android.app.Activity;
import android.content.Context;
import android.graphics.Bitmap;
import com.GlobalProxyLancet;
import com.bytedance.alligator.tools.now.camera.utils.CloseSaveLocalUtils;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.closefriends.api.model.MomentDownloadPicConfig;
import com.ss.android.ugc.aweme.closefriends.api.model.MomentDownloadPicConfigModel;
import com.ss.android.ugc.aweme.closefriends.api.model.MomentDownloadPicTextConfigModel;
import com.ss.android.ugc.aweme.feed.mapmode.utils.MapModeKtxKt;
import com.ss.android.ugc.aweme.normalize.NormalizedExtendData;
import com.ss.android.ugc.pendant.IPendantFactory;
import com.ss.android.ugc.pendant.IVideoPendant;
import com.ss.android.ugc.pendant.ability.GoldPendantService;
import com.ss.android.ugc.pendant_base.impl.PendantFactoryImpl;
import com.ss.android.ugc.pendant_base.upload_stroke.UploadStrokeTaskComponent;
import java.text.SimpleDateFormat;
import java.util.Map;
import kotlin.Lazy;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.ALambdaS550S0200000_25;
import kotlin.jvm.internal.ALambdaS856S0100000_25;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes19.dex */
public class ALambdaS6S1410000_25 extends Lambda implements Function0 {
    public final int $t;
    public Object l1;
    public Object l2;
    public Object l3;
    public Object l4;
    public String s0;
    public boolean z5;

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Object invoke() {
        switch (this.$t) {
            case 0:
                return invoke$0(this);
            case 1:
                return invoke$1(this);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS6S1410000_25 aLambdaS6S1410000_25) {
        final InterfaceC1132230fSc interfaceC1132230fSc = (InterfaceC1132230fSc) GoldPendantService.INSTANCE.query(InterfaceC1132230fSc.class);
        final C1127330fKi c1127330fKiLJ = C1132830fTa.LJ((C1132990fTq) aLambdaS6S1410000_25.l3, null, true);
        final UploadStrokeTaskComponent uploadStrokeTaskComponent = (UploadStrokeTaskComponent) aLambdaS6S1410000_25.l4;
        final boolean z = aLambdaS6S1410000_25.z5;
        final C1132990fTq c1132990fTq = (C1132990fTq) aLambdaS6S1410000_25.l3;
        final String str = aLambdaS6S1410000_25.s0;
        final Function0 function0 = (Function0) aLambdaS6S1410000_25.l2;
        C1126450fJI c1126450fJI = new C1126450fJI(z, interfaceC1132230fSc, c1132990fTq, str, c1127330fKiLJ, function0) { // from class: com.ss.android.ugc.pendant_base.upload_stroke.UploadStrokeTaskComponent$showBubble$1$extendListener$1
            public final UploadStrokeTaskComponent$showBubble$1$extendListener$1$showExtendListener$1 LIZ;
            public final /* synthetic */ String LIZJ;
            public final /* synthetic */ C1127330fKi LIZLLL;
            public final /* synthetic */ Function0<Unit> LJ;

            @Override // X.C1126450fJI, X.InterfaceC1133380fUT
            public final InterfaceC1133320fUN LJ() {
                return this.LIZ;
            }

            @Override // X.C1126450fJI, X.InterfaceC1133320fUN
            public final void onFailed() {
                String strLJI;
                C1134100fVd c1134100fVd = this.LIZIZ.c;
                if (c1134100fVd != null) {
                    strLJI = c1134100fVd.LJI();
                } else {
                    strLJI = null;
                }
                if (Intrinsics.areEqual(strLJI, "low_vv_swipe_up_task")) {
                    if (Intrinsics.areEqual(this.LIZJ, "cold_launch") && this.LIZLLL != null) {
                        this.LIZIZ.LLLIIL();
                        UploadStrokeTaskComponent uploadStrokeTaskComponent2 = this.LIZIZ;
                        C1127330fKi c1127330fKi = this.LIZLLL;
                        uploadStrokeTaskComponent2.getClass();
                        MapModeKtxKt.runOnUiThread(uploadStrokeTaskComponent2, 0L, new ALambdaS856S0100000_25(c1127330fKi, 483));
                    } else {
                        this.LIZIZ.h = false;
                    }
                }
                ALog.i("UploadStrokeTask", "showBubble onFailed");
                Function0<Unit> function02 = this.LJ;
                if (function02 != null) {
                    function02.invoke();
                }
            }

            @Override // X.C1126450fJI, X.InterfaceC1133320fUN
            public final void LIZIZ(boolean z2) {
                ALog.i("UploadStrokeTask", "showBubble onAnimationStart");
            }

            @Override // X.C1126450fJI, X.InterfaceC1133320fUN
            public final void LIZJ(boolean z2) {
                String strLJI;
                ALog.i("UploadStrokeTask", "showBubble onAnimationEnd");
                if (Intrinsics.areEqual(this.LIZJ, "done_task")) {
                    C1134100fVd c1134100fVd = this.LIZIZ.c;
                    if (c1134100fVd != null) {
                        strLJI = c1134100fVd.LJI();
                    } else {
                        strLJI = null;
                    }
                    if (Intrinsics.areEqual(strLJI, "low_vv_swipe_up_task")) {
                        this.LIZIZ.LLLIIL();
                        UploadStrokeTaskComponent uploadStrokeTaskComponent2 = this.LIZIZ;
                        C1127330fKi c1127330fKi = this.LIZLLL;
                        uploadStrokeTaskComponent2.getClass();
                        MapModeKtxKt.runOnUiThread(uploadStrokeTaskComponent2, 0L, new ALambdaS856S0100000_25(c1127330fKi, 483));
                    }
                }
                Function0<Unit> function02 = this.LJ;
                if (function02 != null) {
                    function02.invoke();
                }
            }

            /* JADX WARN: Type inference failed for: r0v0, types: [com.ss.android.ugc.pendant_base.upload_stroke.UploadStrokeTaskComponent$showBubble$1$extendListener$1$showExtendListener$1] */
            {
                this.LIZJ = str;
                this.LIZLLL = c1127330fKiLJ;
                this.LJ = function0;
                this.LIZ = new InterfaceC1133320fUN() { // from class: com.ss.android.ugc.pendant_base.upload_stroke.UploadStrokeTaskComponent$showBubble$1$extendListener$1$showExtendListener$1
                    @Override // X.InterfaceC1133320fUN
                    public final void LJFF(int i) {
                    }

                    @Override // X.InterfaceC1133320fUN
                    public final void onFailed() {
                        ALog.i("UploadStrokeTask", "showBubbleExtend onFailed");
                    }

                    @Override // X.InterfaceC1133320fUN
                    public final void LIZJ(boolean z2) {
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("showBubbleExtend onAnimationEnd, shouldShowAwardAnim:");
                        sb.append(z);
                        ALog.i("UploadStrokeTask", StringBuilderCache.release(sb));
                        if (z) {
                            MapModeKtxKt.runOnUiThread(this, 0L, new ALambdaS550S0200000_25(interfaceC1132230fSc, c1132990fTq, 96));
                        }
                    }

                    @Override // X.InterfaceC1133320fUN
                    public final void LIZIZ(boolean z2) {
                        String strLJI;
                        InterfaceC1126510fJO topView;
                        InterfaceC1128660fMr interfaceC1128660fMr;
                        IVideoPendant iVideoPendantLIZIZ;
                        uploadStrokeTaskComponent.f = true;
                        IPendantFactory iPendantFactoryLJII = PendantFactoryImpl.LJII();
                        if (iPendantFactoryLJII != null && (iVideoPendantLIZIZ = iPendantFactoryLJII.LIZIZ()) != null) {
                            iVideoPendantLIZIZ.stopPendantCount();
                        }
                        C1134100fVd c1134100fVd = uploadStrokeTaskComponent.c;
                        if (c1134100fVd != null) {
                            strLJI = c1134100fVd.LJI();
                        } else {
                            strLJI = null;
                        }
                        if (Intrinsics.areEqual(strLJI, "low_vv_swipe_up_task")) {
                            InterfaceC1126420fJF interfaceC1126420fJF = (InterfaceC1126420fJF) uploadStrokeTaskComponent.a.query(InterfaceC1126420fJF.class);
                            if (interfaceC1126420fJF != null) {
                                topView = interfaceC1126420fJF.getTopView();
                            } else {
                                topView = null;
                            }
                            if (topView instanceof InterfaceC1128660fMr) {
                                interfaceC1128660fMr = (InterfaceC1128660fMr) topView;
                            } else {
                                interfaceC1128660fMr = null;
                            }
                            C1129790fOg c1129790fOg = new C1129790fOg(false, false, null, null, new C1129690fOW(0), null, 191);
                            if (interfaceC1128660fMr != null) {
                                interfaceC1128660fMr.LLIFFJFJJ(c1129790fOg, null);
                            }
                        }
                        ALog.i("UploadStrokeTask", "showBubbleExtend onAnimationStart");
                    }
                };
            }
        };
        if (interfaceC1132230fSc != null) {
            interfaceC1132230fSc.LLLLZ((NormalizedExtendData) aLambdaS6S1410000_25.l1, c1126450fJI);
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS6S1410000_25 aLambdaS6S1410000_25) {
        final MomentDownloadPicConfigModel fallback;
        int height;
        String bgUrl43;
        MomentDownloadPicConfig momentDownloadPicConfig;
        Map<String, MomentDownloadPicConfigModel> styles;
        SimpleDateFormat simpleDateFormat = CloseSaveLocalUtils.LIZ;
        final Activity activity = (Activity) ((Context) aLambdaS6S1410000_25.l1);
        final String str = aLambdaS6S1410000_25.s0;
        Bitmap bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_decodeFile = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_decodeFile((String) ((Ref.ObjectRef) aLambdaS6S1410000_25.l4).element);
        final Long l = (Long) aLambdaS6S1410000_25.l2;
        final Ref.ObjectRef objectRef = (Ref.ObjectRef) aLambdaS6S1410000_25.l4;
        final Context context = (Context) aLambdaS6S1410000_25.l1;
        final boolean z = aLambdaS6S1410000_25.z5;
        final String str2 = aLambdaS6S1410000_25.s0;
        final Function2 function2 = (Function2) aLambdaS6S1410000_25.l3;
        final Function1<String, Unit> function1 = new Function1<String, Unit>() { // from class: com.bytedance.alligator.tools.now.camera.utils.CloseSaveLocalUtils$saveLocalMomentToAlbumAsync$1$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            {
                super(1);
            }

            /* JADX WARN: Multi-variable type inference failed */
            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(String str3) {
                String str4 = str3;
                Ref.ObjectRef<String> objectRef2 = objectRef;
                T t2 = str4;
                if (str4 == null) {
                    t2 = objectRef2.element;
                }
                objectRef2.element = t2;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("saveLocalMomentToAlbumAsync realPath: ");
                sb.append(objectRef.element);
                C1771850w6G.LJI("Polaroid", StringBuilderCache.release(sb));
                SimpleDateFormat simpleDateFormat2 = CloseSaveLocalUtils.LIZ;
                CloseSaveLocalUtils.LJFF(context, objectRef.element, z, str2, function2);
                return Unit.INSTANCE;
            }
        };
        Lazy lazy = CloseSaveLocalUtils.LIZJ;
        MomentDownloadPicConfig momentDownloadPicConfig2 = (MomentDownloadPicConfig) lazy.getValue();
        if (momentDownloadPicConfig2 != null) {
            fallback = momentDownloadPicConfig2.getFallback();
        } else {
            fallback = null;
        }
        if (str != null && str.length() != 0 && (momentDownloadPicConfig = (MomentDownloadPicConfig) lazy.getValue()) != null && (styles = momentDownloadPicConfig.getStyles()) != null) {
            for (Map.Entry<String, MomentDownloadPicConfigModel> entry : styles.entrySet()) {
                String key = entry.getKey();
                MomentDownloadPicConfigModel value = entry.getValue();
                if (StringsKt__StringsKt.contains$default((CharSequence) key, (CharSequence) str, false, 2, (Object) null)) {
                    fallback = value;
                }
            }
        }
        if (fallback != null && bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_decodeFile != null) {
            int width = 1080;
            if (bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_decodeFile.getWidth() == bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_decodeFile.getHeight()) {
                height = 1080;
            } else if (bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_decodeFile.getHeight() * 1440 > bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_decodeFile.getWidth() * 1080) {
                width = (bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_decodeFile.getWidth() * 1440) / bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_decodeFile.getHeight();
                height = 1440;
            } else {
                height = (bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_decodeFile.getHeight() * 1080) / bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_decodeFile.getWidth();
            }
            final Bitmap bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createScaledBitmap = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_createScaledBitmap(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_decodeFile, width, height, false);
            Intrinsics.checkNotNullExpressionValue(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createScaledBitmap, "createScaledBitmap(...)");
            String bgUrl11 = fallback.getBgUrl11();
            String bgUrl432 = fallback.getBgUrl43();
            Function3<String, String, String, Unit> function3 = new Function3<String, String, String, Unit>() { // from class: com.bytedance.alligator.tools.now.camera.utils.CloseSaveLocalUtils$saveImageWithPolaroidStyle$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                /* JADX WARN: Multi-variable type inference failed */
                {
                    super(3);
                }

                @Override // kotlin.jvm.functions.Function3
                public /* bridge */ /* synthetic */ Unit invoke(String str3, String str4, String str5) {
                    String str6 = str3;
                    final String str7 = str4;
                    String str8 = str5;
                    String textFontName = null;
                    if (str6 == null) {
                        function1.invoke(null);
                    } else if (Intrinsics.areEqual(str6, str8) && str7 != null && str7.length() != 0) {
                        Function1<String, Unit> function12 = function1;
                        SimpleDateFormat simpleDateFormat2 = CloseSaveLocalUtils.LIZ;
                        function12.invoke(CloseSaveLocalUtils.LJII(activity, bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createScaledBitmap, str7, fallback, l));
                    } else {
                        MomentDownloadPicTextConfigModel textConfigModel = fallback.getTextConfigModel();
                        if (textConfigModel != null) {
                            textFontName = textConfigModel.getTextFontName();
                        }
                        SimpleDateFormat simpleDateFormat3 = CloseSaveLocalUtils.LIZ;
                        CloseSaveLocalUtils.LIZ(activity, textFontName, false);
                        String str9 = str;
                        final Function1<String, Unit> function13 = function1;
                        final Activity activity2 = activity;
                        final Bitmap bitmap = bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createScaledBitmap;
                        final MomentDownloadPicConfigModel momentDownloadPicConfigModel = fallback;
                        final Long l2 = l;
                        CloseSaveLocalUtils.LIZIZ(str6, str9, false, new Function1<String, Unit>() { // from class: com.bytedance.alligator.tools.now.camera.utils.CloseSaveLocalUtils$saveImageWithPolaroidStyle$1.1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            /* JADX WARN: Multi-variable type inference failed */
                            {
                                super(1);
                            }

                            @Override // kotlin.jvm.functions.Function1
                            public /* bridge */ /* synthetic */ Unit invoke(String str10) {
                                String str11 = str10;
                                if (str11 == null) {
                                    Function1<String, Unit> function14 = function13;
                                    SimpleDateFormat simpleDateFormat4 = CloseSaveLocalUtils.LIZ;
                                    function14.invoke(CloseSaveLocalUtils.LJII(activity2, bitmap, str7, momentDownloadPicConfigModel, l2));
                                } else {
                                    Function1<String, Unit> function15 = function13;
                                    SimpleDateFormat simpleDateFormat5 = CloseSaveLocalUtils.LIZ;
                                    function15.invoke(CloseSaveLocalUtils.LJII(activity2, bitmap, str11, momentDownloadPicConfigModel, l2));
                                }
                                return Unit.INSTANCE;
                            }
                        });
                    }
                    return Unit.INSTANCE;
                }
            };
            if ((bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createScaledBitmap.getWidth() * 1.0f) / bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createScaledBitmap.getHeight() == 1.0f) {
                MomentDownloadPicConfigModel momentDownloadPicConfigModel = (MomentDownloadPicConfigModel) CloseSaveLocalUtils.LIZLLL.getValue();
                if (momentDownloadPicConfigModel != null) {
                    bgUrl43 = momentDownloadPicConfigModel.getBgUrl11();
                } else {
                    bgUrl43 = null;
                }
            } else {
                MomentDownloadPicConfigModel momentDownloadPicConfigModel2 = (MomentDownloadPicConfigModel) CloseSaveLocalUtils.LIZLLL.getValue();
                if (momentDownloadPicConfigModel2 != null) {
                    bgUrl43 = momentDownloadPicConfigModel2.getBgUrl43();
                } else {
                    bgUrl43 = null;
                }
                bgUrl11 = bgUrl432;
            }
            if (str != null && str.length() != 0) {
                function3.invoke(bgUrl11, null, bgUrl43);
            } else {
                CloseSaveLocalUtils.LIZLLL(bgUrl11, new ALambdaS33S2100000_9((Function3) function3, (Function3<? super String, ? super String, ? super String, Unit>) bgUrl11, bgUrl43, (String) 0));
            }
        } else {
            function1.invoke(null);
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS6S1410000_25(C1132990fTq c1132990fTq, C1132990fTq c1132990fTq2, NormalizedExtendData normalizedExtendData, UploadStrokeTaskComponent uploadStrokeTaskComponent, boolean z, String str, Function0<Unit> function0) {
        super(0);
        this.$t = function0;
        this.l3 = c1132990fTq;
        this.l1 = c1132990fTq2;
        this.l4 = normalizedExtendData;
        this.z5 = uploadStrokeTaskComponent;
        this.s0 = z;
        this.l2 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS6S1410000_25(Context context, Context context2, String str, Ref.ObjectRef<String> objectRef, Long l, boolean z, Function2<? super Boolean, ? super String, Unit> function2) {
        super(0);
        this.$t = function2;
        this.l1 = context;
        this.s0 = context2;
        this.l4 = str;
        this.l2 = objectRef;
        this.z5 = l;
        this.l3 = z;
    }
}
