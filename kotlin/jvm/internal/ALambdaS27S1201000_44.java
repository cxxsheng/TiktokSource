package kotlin.jvm.internal;

import X.InterfaceC21441818ov;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.paidlive.component.PaidLiveComponent;
import com.ss.android.ugc.aweme.live.model.PaidLivePingResponse;
import com.ss.android.ugc.aweme.ttuploader.BDUploaderManager;
import com.ss.android.ugc.aweme.ttuploader.model.UploadAuthKeyConfig;
import com.ss.android.ugc.aweme.ttuploader.model.UploadImageConfig;
import com.ss.bduploader.BDImageInfo;
import com.ss.bduploader.BDImageUploader;
import com.ss.bduploader.BDImageUploaderListener;
import java.io.File;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* loaded from: classes40.dex */
public class ALambdaS27S1201000_44 extends Lambda implements Function1 {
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
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS27S1201000_44 aLambdaS27S1201000_44, Object obj) {
        int i = aLambdaS27S1201000_44.i3;
        if (i <= 0) {
            ((PaidLiveComponent) aLambdaS27S1201000_44.l2).LJLIL(aLambdaS27S1201000_44.s0);
        } else {
            ((PaidLiveComponent) aLambdaS27S1201000_44.l2).LJL(i, (Long) aLambdaS27S1201000_44.l1, aLambdaS27S1201000_44.s0);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS27S1201000_44 aLambdaS27S1201000_44, Object obj) {
        if (((PaidLivePingResponse) obj).status_code != 0) {
            int i = aLambdaS27S1201000_44.i3;
            if (i <= 0) {
                ((PaidLiveComponent) aLambdaS27S1201000_44.l2).LJLIL(aLambdaS27S1201000_44.s0);
            } else {
                ((PaidLiveComponent) aLambdaS27S1201000_44.l2).LJL(i, (Long) aLambdaS27S1201000_44.l1, aLambdaS27S1201000_44.s0);
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS27S1201000_44 aLambdaS27S1201000_44, Object obj) throws Exception {
        UploadImageConfig uploadImageConfigLJJLIIIJLJLI;
        UploadAuthKeyConfig uploadAuthKeyConfig = (UploadAuthKeyConfig) obj;
        final BDUploaderManager bDUploaderManager = (BDUploaderManager) aLambdaS27S1201000_44.l2;
        final String str = aLambdaS27S1201000_44.s0;
        final int i = aLambdaS27S1201000_44.i3;
        final InterfaceC21441818ov interfaceC21441818ov = (InterfaceC21441818ov) aLambdaS27S1201000_44.l1;
        if (uploadAuthKeyConfig != null) {
            uploadImageConfigLJJLIIIJLJLI = uploadAuthKeyConfig.LJJLIIIJLJLI();
        } else {
            uploadImageConfigLJJLIIIJLJLI = null;
        }
        bDUploaderManager.getClass();
        try {
            if (uploadImageConfigLJJLIIIJLJLI == null) {
                if (interfaceC21441818ov != null) {
                    interfaceC21441818ov.onFailed("97");
                }
            } else if (TextUtils.isEmpty(str)) {
                if (interfaceC21441818ov != null) {
                    interfaceC21441818ov.onFailed("96");
                }
            } else {
                File file = new File(str);
                if (file.exists() && file.isFile()) {
                    final BDImageUploader bDImageUploaderLIZ = bDUploaderManager.LIZ(uploadImageConfigLJJLIIIJLJLI);
                    if (bDImageUploaderLIZ == null) {
                        if (interfaceC21441818ov != null) {
                            interfaceC21441818ov.onFailed("98");
                        }
                    } else {
                        bDImageUploaderLIZ.setListener(new BDImageUploaderListener() { // from class: X.18ot
                            @Override // com.ss.bduploader.BDImageUploaderListener
                            public final int imageUploadCheckNetState(int i2, int i3) {
                                return -1;
                            }

                            @Override // com.ss.bduploader.BDImageUploaderListener
                            public final void onLog(int i2, int i3, String str2) {
                            }

                            @Override // com.ss.bduploader.BDImageUploaderListener
                            public final void onNotify(int i2, long j, BDImageInfo bDImageInfo) {
                                BDUploaderManager bDUploaderManager2;
                                int i3;
                                if (i2 != 1) {
                                    Long lValueOf = null;
                                    if (i2 != 6) {
                                        if (i2 == 7) {
                                            bDImageUploaderLIZ.close();
                                            if (bDImageInfo != null) {
                                                lValueOf = Long.valueOf(bDImageInfo.mErrorCode);
                                            }
                                            if ((bDUploaderManager.LIZ == 0 || (lValueOf != null && (lValueOf.longValue() == 10401 || lValueOf.longValue() == 10402 || lValueOf.longValue() == 10403 || lValueOf.longValue() == 10408))) && (i3 = (bDUploaderManager2 = bDUploaderManager).LIZ) < 2) {
                                                bDUploaderManager2.LIZ = i3 + 1;
                                                bDUploaderManager2.LIZIZ(str, i, true, interfaceC21441818ov);
                                                return;
                                            } else {
                                                InterfaceC21441818ov interfaceC21441818ov2 = interfaceC21441818ov;
                                                if (interfaceC21441818ov2 == null) {
                                                    return;
                                                }
                                                interfaceC21441818ov2.onFailed(String.valueOf(lValueOf));
                                                return;
                                            }
                                        }
                                        return;
                                    }
                                    bDImageUploaderLIZ.close();
                                    if (bDImageInfo != null && bDImageInfo.mImageTosKey != null) {
                                        InterfaceC21441818ov interfaceC21441818ov3 = interfaceC21441818ov;
                                        if (interfaceC21441818ov3 == null) {
                                            return;
                                        }
                                        interfaceC21441818ov3.onSuccess(bDImageInfo.mImageTosKey);
                                        return;
                                    }
                                    InterfaceC21441818ov interfaceC21441818ov4 = interfaceC21441818ov;
                                    if (interfaceC21441818ov4 == null) {
                                        return;
                                    }
                                    interfaceC21441818ov4.onFailed("100");
                                    return;
                                }
                                InterfaceC21441818ov interfaceC21441818ov5 = interfaceC21441818ov;
                                if (interfaceC21441818ov5 == null) {
                                    return;
                                }
                                interfaceC21441818ov5.LIZ();
                            }
                        });
                        if (str != null) {
                            bDImageUploaderLIZ.setFilePath(1, new String[]{str});
                        }
                        try {
                            bDImageUploaderLIZ.start();
                        } catch (Exception e) {
                            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ttu1.bdu2", "upim", "java/lang/Exception", ProfileManager.VERSION);
                            bDImageUploaderLIZ.close();
                            throw e;
                        }
                    }
                } else if (interfaceC21441818ov != null) {
                    interfaceC21441818ov.onFailed("95");
                }
            }
        } catch (Exception e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.ttu1.bdu2", "upim", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e2);
            if (interfaceC21441818ov != null) {
                interfaceC21441818ov.onFailed("100");
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS27S1201000_44(BDUploaderManager bDUploaderManager, String str, int i, InterfaceC21441818ov interfaceC21441818ov, int i2) {
        super(1);
        this.$t = i2;
        this.l2 = bDUploaderManager;
        this.s0 = str;
        this.i3 = i;
        this.l1 = interfaceC21441818ov;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS27S1201000_44(int i, PaidLiveComponent paidLiveComponent, String str, Long l, int i2) {
        super(1);
        this.$t = i2;
        this.i3 = i;
        this.l2 = paidLiveComponent;
        this.s0 = str;
        this.l1 = l;
    }
}
