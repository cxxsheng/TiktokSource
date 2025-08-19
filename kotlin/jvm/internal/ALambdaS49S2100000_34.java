package kotlin.jvm.internal;

import X.C0FF8;
import X.C1752000vaF;
import X.C1752340van;
import X.C1849320y7D;
import X.C1866710yZG;
import X.C559630LqQ;
import X.InterfaceC1745160vPD;
import X.InterfaceC1746250vQy;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.im.platform.PlatformAbility;
import com.ss.android.ugc.aweme.im.abtest.ImUserAcceptDowngradeSettings;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.vh.story.downloader.VideoDownloader;
import com.ss.android.ugc.aweme.im.sdk.chat.model.EncryptedVideoContent;
import com.ss.android.ugc.aweme.im.sdk.core.IMUserRepository;
import com.ss.android.ugc.aweme.im.sdk.core.UserRequestParam;
import com.ss.android.ugc.aweme.im.sdk.msgdetail.util.Reason;
import com.ss.android.ugc.aweme.im.sdk.videofileplay.model.EncryptModel;
import com.ss.android.ugc.aweme.im.service.model.IMUser;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.ss.android.ugc.aweme.im.service.utils.IMLog2;
import com.ss.android.ugc.aweme.im.service.utils.IMModuleTag;
import com.ss.android.ugc.aweme.video.FileHelper;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* loaded from: classes29.dex */
public class ALambdaS49S2100000_34 extends Lambda implements Function1 {
    public final int $t;
    public Object l2;
    public String s0;
    public String s1;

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

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS49S2100000_34 aLambdaS49S2100000_34, Object obj) {
        final String str = (String) obj;
        if (str != null) {
            ((VideoDownloader) aLambdaS49S2100000_34.l2).LJ.LIZLLL = System.currentTimeMillis();
            final VideoDownloader videoDownloader = (VideoDownloader) aLambdaS49S2100000_34.l2;
            final String str2 = aLambdaS49S2100000_34.s0;
            String str3 = aLambdaS49S2100000_34.s1;
            if (videoDownloader.LIZJ() == null) {
                C559630LqQ.LJI(new NullPointerException("video null"), false, false, 14);
            }
            if (str3 != null) {
                final long jCurrentTimeMillis = System.currentTimeMillis();
                videoDownloader.LJ.LJ = jCurrentTimeMillis;
                PlatformAbility.LIZIZ.getAvTools().LJJIIJ(videoDownloader.LIZ.LIZ, str, str2, str3, new Function0<Unit>() { // from class: com.ss.android.ugc.aweme.im.business.chat.msgcell.vh.story.downloader.VideoDownloader$asyncDecryptVideoIfNeed$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(0);
                    }

                    @Override // kotlin.jvm.functions.Function0
                    public /* bridge */ /* synthetic */ Unit invoke() {
                        long jCurrentTimeMillis2 = System.currentTimeMillis();
                        long j = jCurrentTimeMillis2 - jCurrentTimeMillis;
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append(" decrypt video cost  ");
                        sb.append(j);
                        IMLog.i(StringBuilderCache.release(sb));
                        videoDownloader.LJ.LJFF = jCurrentTimeMillis2;
                        FileHelper.LJIJJ(str);
                        InterfaceC1746250vQy interfaceC1746250vQy = videoDownloader.LIZLLL;
                        if (interfaceC1746250vQy != null) {
                            interfaceC1746250vQy.LIZ(str2);
                        }
                        C1752340van c1752340van = videoDownloader.LJ;
                        c1752340van.getClass();
                        long jCurrentTimeMillis3 = System.currentTimeMillis() - c1752340van.LIZIZ;
                        C1849320y7D c1849320y7D = (C1849320y7D) C1866710yZG.LIZLLL();
                        c1849320y7D.LJIJJLI(jCurrentTimeMillis3, "duration");
                        long j2 = c1752340van.LIZLLL;
                        if (j2 > 0) {
                            long j3 = c1752340van.LIZJ;
                            if (j3 > 0) {
                                long j4 = j2 - j3;
                                c1752340van.LJII = j4;
                                c1849320y7D.LJIJJLI(j4, "download_duration");
                            }
                        }
                        long j5 = c1752340van.LJFF;
                        if (j5 > 0) {
                            long j6 = c1752340van.LJ;
                            if (j6 > 0) {
                                long j7 = j5 - j6;
                                c1752340van.LJI = j7;
                                c1849320y7D.LJIJJLI(j7, "decrypt_duration");
                            }
                        }
                        c1849320y7D.LJJIFFI("source", c1752340van.LIZ);
                        C1866710yZG.LJFF("im_save_video_time", c1849320y7D.builder());
                        IMModuleTag iMModuleTag = IMModuleTag.SAVE_VIDEO;
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("save_video_time = ");
                        sb2.append(jCurrentTimeMillis3);
                        sb2.append(" source = ");
                        sb2.append(c1752340van.LIZ);
                        sb2.append(" downloadDuration = ");
                        sb2.append(c1752340van.LJII);
                        sb2.append(" decryptDuration = ");
                        sb2.append(c1752340van.LJI);
                        IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb2), null);
                        return Unit.INSTANCE;
                    }
                }, new ALambdaS159S1100000_34(str, videoDownloader, 5));
            } else {
                InterfaceC1746250vQy interfaceC1746250vQy = videoDownloader.LIZLLL;
                if (interfaceC1746250vQy != null) {
                    interfaceC1746250vQy.LIZ(str2);
                }
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS49S2100000_34 aLambdaS49S2100000_34, Object obj) {
        IMUser iMUser = (IMUser) obj;
        IMModuleTag iMModuleTag = IMModuleTag.SMART_CLIENT;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("SingleChatUserInfo fetching by Preloader source = ");
        sb.append(aLambdaS49S2100000_34.s1);
        IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb), null);
        C0FF8 c0ff8 = new C0FF8();
        c0ff8.LIZIZ(UserRequestParam.Scene.NET);
        c0ff8.LIZJ(aLambdaS49S2100000_34.s1);
        c0ff8.LIZ.LIZ = ((IMUser) aLambdaS49S2100000_34.l2).getUid();
        String secUid = ((IMUser) aLambdaS49S2100000_34.l2).getSecUid();
        UserRequestParam userRequestParam = c0ff8.LIZ;
        userRequestParam.LIZIZ = secUid;
        boolean z = false;
        userRequestParam.LJII = false;
        c0ff8.LIZ("wish_flag", ProfileManager.VERSION);
        if (iMUser != null && ((Boolean) ImUserAcceptDowngradeSettings.LIZ.getValue()).booleanValue()) {
            z = true;
        }
        c0ff8.LIZ("accept_downgrade", String.valueOf(z));
        IMUserRepository.LJIILJJIL(c0ff8.LIZ, new ALambdaS85S1000000_34(aLambdaS49S2100000_34.s0, 13));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS49S2100000_34 aLambdaS49S2100000_34, Object obj) {
        String avaliableSkey;
        String secretKey;
        String secretKey2;
        C1752000vaF c1752000vaF = (C1752000vaF) obj;
        if (c1752000vaF == null) {
            InterfaceC1746250vQy interfaceC1746250vQy = ((VideoDownloader) aLambdaS49S2100000_34.l2).LIZLLL;
            if (interfaceC1746250vQy != null) {
                interfaceC1746250vQy.LIZIZ(Reason.NET_ERROR);
            }
        } else {
            EncryptModel encryptModelLIZIZ = c1752000vaF.LIZIZ();
            String playUrl = null;
            if (encryptModelLIZIZ != null) {
                EncryptedVideoContent encryptedVideoContentLIZJ = ((VideoDownloader) aLambdaS49S2100000_34.l2).LIZJ();
                if (encryptedVideoContentLIZJ != null) {
                    secretKey2 = encryptedVideoContentLIZJ.getSecretKey();
                } else {
                    secretKey2 = null;
                }
                avaliableSkey = encryptModelLIZIZ.getAvaliableSkey(secretKey2);
            } else {
                avaliableSkey = null;
            }
            IMModuleTag iMModuleTag = IMModuleTag.SAVE_VIDEO;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("startDownloadVideo tosKey ");
            sb.append(aLambdaS49S2100000_34.s1);
            sb.append(" getAvaliableSkey ");
            sb.append(avaliableSkey);
            sb.append(" old key ");
            EncryptedVideoContent encryptedVideoContentLIZJ2 = ((VideoDownloader) aLambdaS49S2100000_34.l2).LIZJ();
            if (encryptedVideoContentLIZJ2 != null) {
                secretKey = encryptedVideoContentLIZJ2.getSecretKey();
            } else {
                secretKey = null;
            }
            sb.append(secretKey);
            IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb), null);
            PlatformAbility platformAbility = PlatformAbility.LIZIZ;
            if (!platformAbility.getAvTools().LJIIZILJ()) {
                InterfaceC1745160vPD avTools = platformAbility.getAvTools();
                VideoDownloader videoDownloader = (VideoDownloader) aLambdaS49S2100000_34.l2;
                avTools.LJIIIZ(true, videoDownloader.LIZ.LIZ, new ALambdaS26S2200000_34(videoDownloader, c1752000vaF, aLambdaS49S2100000_34.s0, avaliableSkey, 1), new ALambdaS865S0100000_34((VideoDownloader) aLambdaS49S2100000_34.l2, 542));
            } else {
                VideoDownloader videoDownloader2 = (VideoDownloader) aLambdaS49S2100000_34.l2;
                EncryptModel encryptModelLIZIZ2 = c1752000vaF.LIZIZ();
                if (encryptModelLIZIZ2 != null) {
                    playUrl = encryptModelLIZIZ2.getPlayUrl();
                }
                videoDownloader2.LIZIZ(playUrl, aLambdaS49S2100000_34.s0, avaliableSkey);
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS49S2100000_34(String str, IMUser iMUser, String str2, int i) {
        super(1);
        this.$t = i;
        this.s1 = str;
        this.l2 = iMUser;
        this.s0 = str2;
    }

    /*  JADX ERROR: NullPointerException in pass: InitCodeVariables
        java.lang.NullPointerException
        */
    public ALambdaS49S2100000_34(com.ss.android.ugc.aweme.im.business.chat.msgcell.vh.story.downloader.VideoDownloader r3, java.lang.String r4, java.lang.String r5, int r6) {
        /*
            r2 = this;
            r2.$t = r6
            if (r6 == 0) goto L10
            r1 = r2
            r1.l2 = r3
            r1.s1 = r4
            r1.s0 = r5
            r0 = 1
        Lc:
            r1.<init>(r0)
            return
        L10:
            r1 = r2
            r1.l2 = r3
            r1.s0 = r4
            r1.s1 = r5
            r0 = 1
            goto Lc
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS49S2100000_34.<init>(com.ss.android.ugc.aweme.im.business.chat.msgcell.vh.story.downloader.VideoDownloader, java.lang.String, java.lang.String, int):void");
    }
}
