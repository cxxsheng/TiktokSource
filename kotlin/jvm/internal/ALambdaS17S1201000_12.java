package kotlin.jvm.internal;

import X.C0L08;
import X.C0L09;
import X.C0TF3;
import X.C432050Gq8;
import X.C505610JlU;
import X.C505630JlW;
import X.C505640JlX;
import X.C505650JlY;
import X.C505670Jla;
import X.C505680Jlb;
import X.C542930LAy;
import X.InterfaceC497690JWy;
import Y.AConsumerS99S0100000_12;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.NetworkUtils;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.commerce.sdk.hostimpl.media.HostUploadFileAbility;
import com.ss.android.ugc.aweme.music.collect.CollectMusicManager;
import com.ss.android.ugc.aweme.music.collect.CollectMusicManager$cacheCollectMusic$1;
import com.ss.android.ugc.aweme.music.model.CollectedMusicList;
import com.ss.android.ugc.aweme.services.IExternalService;
import com.ss.android.ugc.aweme.services.composer.edit.EditComposerDsl;
import com.ss.android.ugc.aweme.services.external.AuthConfig;
import com.ss.android.ugc.aweme.services.external.IECommerceIMService;
import com.ss.android.ugc.aweme.services.social.closefriends.IMomentPublishModel;
import com.ss.android.ugc.aweme.teen.base.utils.UiExtKt;
import com.ss.android.ugc.aweme.teen.profile.api.BuildImageUrLApi;
import com.ss.android.ugc.aweme.teen.profile.bduploader.UploadAuthKeyConfig;
import com.ss.android.ugc.aweme.teen.profile.bduploader.UploadImageConfig;
import com.ss.android.ugc.aweme.teen.profile.util.TeenBDUploaderManager;
import com.ss.android.ugc.aweme.utils.ObjectExtKt;
import com.ss.bduploader.BDImageInfo;
import com.ss.bduploader.BDImageUploader;
import com.ss.bduploader.BDImageUploaderListener;
import com.ss.ugc.aweme.EditComposerBasicInfo;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.schedulers.Schedulers;
import java.io.File;
import kotlin.Result;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.ALambdaS896S0100000_12;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.GlobalScope;

/* loaded from: classes5.dex */
public class ALambdaS17S1201000_12 extends Lambda implements Function1 {
    public final int $t;
    public int i3;
    public Object l1;
    public Object l2;
    public String s0;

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
            case 4:
                return invoke$4(this, obj);
            case 5:
                return invoke$5(this, obj);
            case 6:
                return invoke$6(this, obj);
            case 7:
                return invoke$7(this, obj);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS17S1201000_12 aLambdaS17S1201000_12, Object obj) {
        IExternalService execute = (IExternalService) obj;
        Intrinsics.checkNotNullParameter(execute, "$this$execute");
        IECommerceIMService iECommerceIMServiceEcommerceIMService = execute.ecommerceIMService();
        String str = aLambdaS17S1201000_12.s0;
        iECommerceIMServiceEcommerceIMService.uploadVideo(str, aLambdaS17S1201000_12.i3, (AuthConfig) aLambdaS17S1201000_12.l1, new ALambdaS137S1100000_12((HostUploadFileAbility) aLambdaS17S1201000_12.l2, str, 10), new ALambdaS137S1100000_12((HostUploadFileAbility) aLambdaS17S1201000_12.l2, aLambdaS17S1201000_12.s0, 11));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS17S1201000_12 aLambdaS17S1201000_12, Object obj) {
        C505650JlY c505650JlY = (C505650JlY) obj;
        if (c505650JlY != null && c505650JlY.LIZIZ() == 0) {
            ((Function3) aLambdaS17S1201000_12.l1).invoke(aLambdaS17S1201000_12.s0, Integer.valueOf(aLambdaS17S1201000_12.i3), c505650JlY.LIZ());
        }
        ((Function1) aLambdaS17S1201000_12.l2).invoke(Integer.valueOf(aLambdaS17S1201000_12.i3));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$5(ALambdaS17S1201000_12 aLambdaS17S1201000_12, Object obj) {
        C505610JlU c505610JlULIZ;
        C505640JlX c505640JlX = (C505640JlX) obj;
        if (c505640JlX != null && c505640JlX.LIZIZ() == 0) {
            Function3 function3 = (Function3) aLambdaS17S1201000_12.l1;
            String str = aLambdaS17S1201000_12.s0;
            Integer numValueOf = Integer.valueOf(aLambdaS17S1201000_12.i3);
            C505630JlW c505630JlWLIZ = c505640JlX.LIZ();
            if (c505630JlWLIZ != null) {
                c505610JlULIZ = c505630JlWLIZ.LIZ();
            } else {
                c505610JlULIZ = null;
            }
            function3.invoke(str, numValueOf, c505610JlULIZ);
        }
        ((Function1) aLambdaS17S1201000_12.l2).invoke(Integer.valueOf(aLambdaS17S1201000_12.i3));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS17S1201000_12 aLambdaS17S1201000_12, Object obj) {
        EditComposerBasicInfo basicInfo;
        EditComposerDsl editor = (EditComposerDsl) obj;
        Intrinsics.checkNotNullParameter(editor, "$this$editor");
        editor.canvas(new ALambdaS16S1101000_12(aLambdaS17S1201000_12.i3, (IMomentPublishModel) aLambdaS17S1201000_12.l1, aLambdaS17S1201000_12.s0, 2));
        editor.music(AFLambdaS365S0000000_12.get$arr$(183));
        C542930LAy c542930LAy = (C542930LAy) aLambdaS17S1201000_12.l2;
        IMomentPublishModel iMomentPublishModel = (IMomentPublishModel) aLambdaS17S1201000_12.l1;
        c542930LAy.getClass();
        editor.basic(new ALambdaS485S0200000_12(iMomentPublishModel, c542930LAy, 51));
        if (Intrinsics.areEqual(((IMomentPublishModel) aLambdaS17S1201000_12.l1).getSourceType(), "voice") && C432050Gq8.LIZJ(((IMomentPublishModel) aLambdaS17S1201000_12.l1).getCoverFilePath()) && (basicInfo = editor.getBasicInfo()) != null) {
            basicInfo.setCover(((IMomentPublishModel) aLambdaS17S1201000_12.l1).getCoverFilePath());
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS17S1201000_12 aLambdaS17S1201000_12, Object obj) {
        CollectedMusicList collectedMusicList = (CollectedMusicList) obj;
        if (collectedMusicList != null) {
            Continuation continuation = (Continuation) aLambdaS17S1201000_12.l1;
            Result.m1866constructorimpl(collectedMusicList);
            continuation.resumeWith(collectedMusicList);
            if ((((InterfaceC497690JWy) ((CollectMusicManager) aLambdaS17S1201000_12.l2).LJIIIIZZ.getValue()).isTeenModeOn() && Intrinsics.areEqual(aLambdaS17S1201000_12.s0, "0")) || aLambdaS17S1201000_12.i3 == 0) {
                ((CollectMusicManager) aLambdaS17S1201000_12.l2).getClass();
                BuildersKt__Builders_commonKt.launch$default(GlobalScope.INSTANCE, null, null, new CollectMusicManager$cacheCollectMusic$1(collectedMusicList, null), 3, null);
            }
        } else {
            Continuation continuation2 = (Continuation) aLambdaS17S1201000_12.l1;
            Result.m1866constructorimpl(null);
            continuation2.resumeWith(null);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(ALambdaS17S1201000_12 aLambdaS17S1201000_12, Object obj) {
        Throwable th = (Throwable) obj;
        C0TF3 c0tf3 = ((C505670Jla) aLambdaS17S1201000_12.l2).LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append(aLambdaS17S1201000_12.s0);
        sb.append(" network error: ");
        sb.append(ObjectExtKt.getStatusCode(-1, th));
        sb.append(",\n ");
        sb.append(th.getStackTrace());
        sb.append(",\n ");
        sb.append(th);
        c0tf3.LIZ(StringBuilderCache.release(sb));
        ((Function1) aLambdaS17S1201000_12.l1).invoke(Integer.valueOf(aLambdaS17S1201000_12.i3));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$6(ALambdaS17S1201000_12 aLambdaS17S1201000_12, Object obj) {
        Throwable th = (Throwable) obj;
        C0TF3 c0tf3 = ((C505680Jlb) aLambdaS17S1201000_12.l2).LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append(aLambdaS17S1201000_12.s0);
        sb.append(" network error: ");
        sb.append(ObjectExtKt.getStatusCode(-1, th));
        sb.append(",\n ");
        sb.append(th.getStackTrace());
        sb.append(",\n ");
        sb.append(th);
        c0tf3.LIZ(StringBuilderCache.release(sb));
        ((Function1) aLambdaS17S1201000_12.l1).invoke(Integer.valueOf(aLambdaS17S1201000_12.i3));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$7(ALambdaS17S1201000_12 aLambdaS17S1201000_12, Object obj) throws Exception {
        UploadImageConfig uploadImageConfigLJJLIIIJLJLI;
        UploadAuthKeyConfig uploadAuthKeyConfig = (UploadAuthKeyConfig) obj;
        final TeenBDUploaderManager teenBDUploaderManager = (TeenBDUploaderManager) aLambdaS17S1201000_12.l2;
        final String str = aLambdaS17S1201000_12.s0;
        final int i = aLambdaS17S1201000_12.i3;
        final C0L08 c0l08 = (C0L08) aLambdaS17S1201000_12.l1;
        if (uploadAuthKeyConfig != null) {
            uploadImageConfigLJJLIIIJLJLI = uploadAuthKeyConfig.LJJLIIIJLJLI();
        } else {
            uploadImageConfigLJJLIIIJLJLI = null;
        }
        teenBDUploaderManager.getClass();
        try {
            if (uploadImageConfigLJJLIIIJLJLI == null) {
                if (c0l08 != null) {
                    c0l08.onFailed("97");
                }
            } else if (TextUtils.isEmpty(str)) {
                if (c0l08 != null) {
                    c0l08.onFailed("96");
                }
            } else {
                File file = new File(str);
                if (file.exists() && file.isFile()) {
                    final BDImageUploader bDImageUploaderLIZ = teenBDUploaderManager.LIZ(uploadImageConfigLJJLIIIJLJLI);
                    if (bDImageUploaderLIZ == null) {
                        if (c0l08 != null) {
                            c0l08.onFailed("98");
                        }
                    } else {
                        bDImageUploaderLIZ.setListener(new BDImageUploaderListener() { // from class: com.ss.android.ugc.aweme.teen.profile.util.TeenBDUploaderManager$uploadImage$3
                            @Override // com.ss.bduploader.BDImageUploaderListener
                            public final void onLog(int i2, int i3, String str2) {
                            }

                            @Override // com.ss.bduploader.BDImageUploaderListener
                            public final int imageUploadCheckNetState(int i2, int i3) {
                                return NetworkUtils.isNetworkAvailable(UiExtKt.LJI()) ? 1 : 0;
                            }

                            @Override // com.ss.bduploader.BDImageUploaderListener
                            public final void onNotify(int i2, long j, BDImageInfo bDImageInfo) {
                                String str2;
                                Long lValueOf;
                                TeenBDUploaderManager teenBDUploaderManager2;
                                int i3;
                                if (i2 != 1) {
                                    if (i2 != 6) {
                                        if (i2 == 7) {
                                            bDImageUploaderLIZ.close();
                                            if (bDImageInfo != null) {
                                                lValueOf = Long.valueOf(bDImageInfo.mErrorCode);
                                                if (lValueOf != null && ((lValueOf.longValue() == 10401 || lValueOf.longValue() == 10402 || lValueOf.longValue() == 10403 || lValueOf.longValue() == 10408) && (i3 = (teenBDUploaderManager2 = teenBDUploaderManager).LIZ) < 2)) {
                                                    teenBDUploaderManager2.LIZ = i3 + 1;
                                                    teenBDUploaderManager2.LIZIZ(str, i, true, c0l08);
                                                    return;
                                                }
                                            } else {
                                                lValueOf = null;
                                            }
                                            C0L08 c0l082 = c0l08;
                                            if (c0l082 == null) {
                                                return;
                                            }
                                            c0l082.onFailed(String.valueOf(lValueOf));
                                            return;
                                        }
                                        return;
                                    }
                                    bDImageUploaderLIZ.close();
                                    if (bDImageInfo == null || (str2 = bDImageInfo.mImageTosKey) == null) {
                                        return;
                                    }
                                    C0L08 c0l083 = c0l08;
                                    BuildImageUrLApi.LIZ(new C0L09(str2)).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS99S0100000_12((Function1) new ALambdaS896S0100000_12(c0l083, 964), 102), new AConsumerS99S0100000_12((Function1) new ALambdaS896S0100000_12(c0l083, 965), 102));
                                    return;
                                }
                                C0L08 c0l084 = c0l08;
                                if (c0l084 == null) {
                                    return;
                                }
                                c0l084.LIZ();
                            }
                        });
                        if (str != null) {
                            bDImageUploaderLIZ.setFilePath(1, new String[]{str});
                        }
                        try {
                            bDImageUploaderLIZ.start();
                        } catch (Exception e) {
                            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.te.pr.uti.tee11", "upim", "java/lang/Exception", ProfileManager.VERSION);
                            bDImageUploaderLIZ.close();
                            throw e;
                        }
                    }
                } else if (c0l08 != null) {
                    c0l08.onFailed("95");
                }
            }
        } catch (Exception e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.te.pr.uti.tee11", "upim", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e2);
            if (c0l08 != null) {
                c0l08.onFailed("100");
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS17S1201000_12(C542930LAy c542930LAy, IMomentPublishModel iMomentPublishModel, int i, String str, int i2) {
        super(1);
        this.$t = i2;
        this.l2 = c542930LAy;
        this.l1 = iMomentPublishModel;
        this.i3 = i;
        this.s0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS17S1201000_12(String str, int i, AuthConfig authConfig, HostUploadFileAbility hostUploadFileAbility, int i2) {
        super(1);
        this.$t = i2;
        this.s0 = str;
        this.i3 = i;
        this.l1 = authConfig;
        this.l2 = hostUploadFileAbility;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS17S1201000_12(TeenBDUploaderManager teenBDUploaderManager, String str, int i, C0L08 c0l08, int i2) {
        super(1);
        this.$t = i2;
        this.l2 = teenBDUploaderManager;
        this.s0 = str;
        this.i3 = i;
        this.l1 = c0l08;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS17S1201000_12(Function3 function3, Function3<? super String, ? super Integer, ? super C505610JlU, Unit> function32, String str, int i, Function1<? super Integer, Unit> function1) {
        super(1);
        this.$t = function1;
        this.l1 = function3;
        this.s0 = function32;
        this.i3 = str;
        this.l2 = i;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS17S1201000_12(C505680Jlb c505680Jlb, C505680Jlb c505680Jlb2, String str, Function1<? super Integer, Unit> function1, int i) {
        super(1);
        this.$t = i;
        this.l2 = c505680Jlb;
        this.s0 = c505680Jlb2;
        this.l1 = str;
        this.i3 = function1;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS17S1201000_12(Continuation continuation, Continuation<? super CollectedMusicList> continuation2, CollectMusicManager collectMusicManager, String str, int i) {
        super(1);
        this.$t = i;
        this.l1 = continuation;
        this.l2 = continuation2;
        this.s0 = collectMusicManager;
        this.i3 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS17S1201000_12(C505670Jla c505670Jla, C505670Jla c505670Jla2, String str, Function1<? super Integer, Unit> function1, int i) {
        super(1);
        this.$t = i;
        this.l2 = c505670Jla;
        this.s0 = c505670Jla2;
        this.l1 = str;
        this.i3 = function1;
    }
}
