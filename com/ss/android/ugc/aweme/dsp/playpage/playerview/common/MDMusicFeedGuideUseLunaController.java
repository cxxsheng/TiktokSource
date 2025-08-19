package com.ss.android.ugc.aweme.dsp.playpage.playerview.common;

import X.C2193201Aln;
import X.C2194521Anv;
import X.C2195461ApR;
import X.C2196061AqP;
import X.C2196071AqQ;
import X.C2196121AqV;
import X.C2197501Asj;
import X.HandlerC2196081AqR;
import X.InterfaceC2193541AmL;
import X.InterfaceC2196901Arl;
import android.os.Looper;
import android.os.Message;
import android.view.View;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.services.apm.api.EnsureManager;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.dsp.common.utils.MusicKVUtils;
import com.ss.android.ugc.aweme.dsp.common.utils.MusicLoggerUtil;
import com.ss.android.ugc.aweme.dsp.luna.GuideUseLunaUtils;
import com.ss.android.ugc.aweme.dsp.luna.event.DirectToLunaClickArea;
import com.ss.android.ugc.aweme.dsp.luna.event.DirectToLunaType;
import com.ss.android.ugc.aweme.dsp.playerservice.datasource.MDLunaDataSource;
import com.ss.android.ugc.aweme.lego.experiment.ReportExperiment;
import com.ss.android.ugc.aweme.music.model.MusicDiversion;
import com.ss.android.ugc.aweme.musicdsp.MDMediaStruct;
import com.ss.android.ugc.aweme.player.player.PageContext;
import com.ss.android.ugc.aweme.utils.DebounceOnClickListener;
import com.ss.android.ugc.bytex.async.stack.StackCarrier;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import java.util.HashMap;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS344S0000000_46;
import kotlin.jvm.internal.ALambdaS268S0300000_46;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt___RangesKt;

/* loaded from: classes42.dex */
public final class MDMusicFeedGuideUseLunaController {
    public static final /* synthetic */ int LJIJI = 0;
    public final View LIZ;
    public final InterfaceC2196901Arl LIZIZ;
    public final Lazy LIZJ;
    public final HandlerC2196081AqR LIZLLL;
    public C2196121AqV LJ;
    public View LJFF;
    public View LJI;
    public TextView LJII;
    public TextView LJIIIIZZ;
    public View LJIIIZ;
    public View LJIIJ;
    public TextView LJIIJJI;
    public TextView LJIIL;
    public TextView LJIILIIL;
    public C2194521Anv LJIILJJIL;
    public final Lazy LJIILL;
    public final Lazy LJIILLIIL;
    public final Lazy LJIIZILJ;
    public final C2196071AqQ LJIJ;

    public final C2196061AqP LIZ() {
        return (C2196061AqP) this.LIZJ.getValue();
    }

    public final void LJIIIIZZ() {
        String strLJIIIZ;
        if (GuideUseLunaUtils.LJIL(false)) {
            strLJIIIZ = LIZ().LJIIIIZZ();
            if (strLJIIIZ == null) {
                strLJIIIZ = "去打开";
            }
        } else {
            strLJIIIZ = LIZ().LJIIIZ();
            if (strLJIIIZ == null) {
                strLJIIIZ = "去下载";
            }
        }
        TextView textView = this.LJIILIIL;
        if (textView != null) {
            textView.setText(strLJIIIZ);
        }
    }

    public final void LIZIZ(boolean z) {
        View view;
        QmiHandler.removeMessages2(this.LIZLLL, 1);
        C2196121AqV c2196121AqV = this.LJ;
        if (c2196121AqV != null) {
            c2196121AqV.LIZ.LIZIZ.cancel();
        }
        View view2 = this.LJFF;
        if (view2 == null || (view = this.LJIIIZ) == null) {
            return;
        }
        if (z) {
            ALambdaS268S0300000_46 aLambdaS268S0300000_46 = new ALambdaS268S0300000_46(view2, view, this, 14);
            C2197501Asj c2197501Asj = new C2197501Asj();
            aLambdaS268S0300000_46.invoke(c2197501Asj);
            C2196121AqV c2196121AqV2 = new C2196121AqV(c2197501Asj);
            c2196121AqV2.LIZ();
            this.LJ = c2196121AqV2;
            return;
        }
        LIZJ(view2, view);
    }

    /* JADX WARN: Removed duplicated region for block: B:37:0x009a A[PHI: r0
      0x009a: PHI (r0v11 java.lang.String) = (r0v10 java.lang.String), (r0v18 java.lang.String) binds: [B:33:0x008e, B:20:0x0052] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJ(com.ss.android.ugc.aweme.dsp.luna.event.DirectToLunaType r15) {
        /*
            r14 = this;
            X.1Anv r5 = r14.LJIILJJIL
            if (r5 != 0) goto L5
            return
        L5:
            X.1Arl r0 = r14.LIZIZ
            X.1AmL r0 = r0.LIZ()
            r7 = 0
            if (r0 == 0) goto Lb0
            com.ss.android.ugc.aweme.player.player.PageContext r1 = r0.LJIILIIL()
        L12:
            java.lang.String r0 = "directType"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r15, r0)
            java.util.HashMap r8 = com.ss.android.ugc.aweme.dsp.common.utils.MusicLoggerUtil.LJFF(r5, r1)
            java.lang.String r1 = "direct_type"
            java.lang.String r0 = r15.getValue()
            r8.put(r1, r0)
            boolean r6 = r5 instanceof com.ss.android.ugc.aweme.dsp.playerservice.datasource.MDLunaDataSource
            java.lang.String r4 = "Src is Dsp, but Dsp original src is null"
            java.lang.String r3 = "Src is luna, but luna src is null"
            if (r6 == 0) goto L9c
            r0 = r5
            com.ss.android.ugc.aweme.dsp.playerservice.datasource.MDLunaDataSource r0 = (com.ss.android.ugc.aweme.dsp.playerservice.datasource.MDLunaDataSource) r0
            r0.getLunaOriginData()
            java.lang.String r2 = X.C2193201Aln.LIZJ(r5)
            if (r2 != 0) goto L3c
            com.bytedance.services.apm.api.EnsureManager.ensureNotReachHere(r3)
        L3b:
            r2 = r7
        L3c:
            java.lang.String r1 = ""
            if (r2 != 0) goto L41
            r2 = r1
        L41:
            java.lang.String r0 = "music_id"
            r8.put(r0, r2)
            if (r6 == 0) goto L80
            r0 = r5
            com.ss.android.ugc.aweme.dsp.playerservice.datasource.MDLunaDataSource r0 = (com.ss.android.ugc.aweme.dsp.playerservice.datasource.MDLunaDataSource) r0
            r0.getLunaOriginData()
            java.lang.String r0 = X.C2193201Aln.LIZ(r5)
            if (r0 != 0) goto L9a
            com.bytedance.services.apm.api.EnsureManager.ensureNotReachHere(r3)
        L57:
            java.lang.String r0 = "meta_song_id"
            r8.put(r0, r1)
            r0 = 0
            boolean r0 = com.ss.android.ugc.aweme.dsp.luna.GuideUseLunaUtils.LJIL(r0)
            if (r0 == 0) goto L7d
            java.lang.String r1 = "1"
        L65:
            java.lang.String r0 = "is_install_luna"
            r8.put(r0, r1)
            com.ss.android.ugc.aweme.dsp.common.utils.MusicLoggerUtil.LIZJ(r8)
            java.lang.String r7 = "dsp_to_luna_show"
            java.lang.String r9 = "com.ss.android.ugc.aweme.dsp.common.utils.MusicLoggerUtil"
            java.lang.String r10 = "com.ss.android.ugc.aweme.dsp.common.utils.MusicLoggerUtil"
            java.lang.String r11 = "logDSPFeedUseLunaGuideShow"
            java.lang.String r12 = "(Lcom/ss/android/ugc/aweme/player/player/PageContext;Lcom/ss/android/ugc/aweme/dsp/playerservice/datasource/MDDataSource;Lcom/ss/android/ugc/aweme/dsp/luna/event/DirectToLunaType;)V"
            java.lang.String r13 = "0"
            com.ss.android.ugc.aweme.common.TrackerAttributionWrapper.mobClickHelperOnEventV3(r7, r8, r9, r10, r11, r12, r13)
            return
        L7d:
            java.lang.String r1 = "0"
            goto L65
        L80:
            com.ss.android.ugc.aweme.musicdsp.MDMediaStruct r0 = r5.LIZ
            if (r0 == 0) goto L90
            com.ss.android.ugc.aweme.music.model.MusicDiversion r0 = r5.getMusicDiversion()
            if (r0 == 0) goto L90
            java.lang.String r0 = r0.getLunaSongId()
            if (r0 != 0) goto L9a
        L90:
            boolean r0 = r5.getReallyPlayable()
            if (r0 == 0) goto L57
            com.bytedance.services.apm.api.EnsureManager.ensureNotReachHere(r4)
            goto L57
        L9a:
            r1 = r0
            goto L57
        L9c:
            com.ss.android.ugc.aweme.musicdsp.MDMediaStruct r0 = r5.LIZ
            if (r0 == 0) goto La6
            java.lang.String r2 = r0.getId()
            if (r2 != 0) goto L3c
        La6:
            boolean r0 = r5.getReallyPlayable()
            if (r0 == 0) goto L3b
            com.bytedance.services.apm.api.EnsureManager.ensureNotReachHere(r4)
            goto L3b
        Lb0:
            r1 = r7
            goto L12
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.dsp.playpage.playerview.common.MDMusicFeedGuideUseLunaController.LJ(com.ss.android.ugc.aweme.dsp.luna.event.DirectToLunaType):void");
    }

    public static final void LIZJ(View view, View view2) {
        view.setVisibility(0);
        view2.setVisibility(8);
        view.setAlpha(1.0f);
        view2.setAlpha(1.0f);
        view.setScaleX(1.0f);
        view.setScaleY(1.0f);
        view2.setScaleX(1.0f);
        view2.setScaleY(1.0f);
    }

    /* JADX WARN: Type inference failed for: r0v20, types: [X.1AqQ] */
    public MDMusicFeedGuideUseLunaController(MDMusicInfoView host, C2195461ApR hostController) {
        Intrinsics.checkNotNullParameter(host, "host");
        Intrinsics.checkNotNullParameter(hostController, "hostController");
        this.LIZ = host;
        this.LIZIZ = hostController;
        this.LIZJ = LazyKt__LazyJVMKt.lazy(AFLambdaS344S0000000_46.get$arr$(243));
        final Looper looperCom_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper();
        TransmitHandler transmitHandler = new TransmitHandler(looperCom_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper) { // from class: X.1AqR
            @Override // android.os.Handler
            public final void handleMessage(Message message) {
                try {
                    StackCarrier.replay(message);
                    LJI(message);
                } finally {
                    StackCarrier.restore();
                }
            }

            /* JADX WARN: Removed duplicated region for block: B:35:0x009a A[PHI: r0
              0x009a: PHI (r0v35 java.lang.String) = (r0v34 java.lang.String), (r0v39 java.lang.String) binds: [B:31:0x008e, B:22:0x0066] A[DONT_GENERATE, DONT_INLINE]] */
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final void LJI(android.os.Message r15) {
                /*
                    Method dump skipped, instructions count: 294
                    To view this dump add '--comments-level debug' option
                */
                throw new UnsupportedOperationException("Method not decompiled: X.HandlerC2196081AqR.LJI(android.os.Message):void");
            }
        };
        QmiHandler.setName2(transmitHandler, "MDMusicFeedGuideUseLunaController_<init>_handler");
        this.LIZLLL = (HandlerC2196081AqR) transmitHandler;
        this.LJIILL = LazyKt__LazyJVMKt.lazy(AFLambdaS344S0000000_46.get$arr$(241));
        this.LJIILLIIL = LazyKt__LazyJVMKt.lazy(AFLambdaS344S0000000_46.get$arr$(242));
        this.LJIIZILJ = LazyKt__LazyJVMKt.lazy(AFLambdaS344S0000000_46.get$arr$(ReportExperiment.MASK_REPORT));
        this.LJIJ = new DebounceOnClickListener() { // from class: X.1AqQ
            /* JADX WARN: Removed duplicated region for block: B:111:0x0242 A[PHI: r12
              0x0242: PHI (r12v6 java.lang.String) = (r12v3 java.lang.String), (r12v7 java.lang.String) binds: [B:110:0x0240, B:108:0x023c] A[DONT_GENERATE, DONT_INLINE]] */
            /* JADX WARN: Removed duplicated region for block: B:115:0x024c A[PHI: r12
              0x024c: PHI (r12v4 java.lang.String) = (r12v3 java.lang.String), (r12v6 java.lang.String), (r12v6 java.lang.String) binds: [B:110:0x0240, B:112:0x0244, B:114:0x024a] A[DONT_GENERATE, DONT_INLINE]] */
            /* JADX WARN: Removed duplicated region for block: B:129:0x0281  */
            /* JADX WARN: Removed duplicated region for block: B:132:0x0291  */
            /* JADX WARN: Removed duplicated region for block: B:135:0x029b  */
            /* JADX WARN: Removed duplicated region for block: B:142:0x02ba  */
            /* JADX WARN: Removed duplicated region for block: B:143:0x02bd  */
            /* JADX WARN: Removed duplicated region for block: B:144:0x02c0  */
            @Override // com.ss.android.ugc.aweme.utils.DebounceOnClickListener
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final void doClick(android.view.View r57) {
                /*
                    Method dump skipped, instructions count: 878
                    To view this dump add '--comments-level debug' option
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C2196071AqQ.doClick(android.view.View):void");
            }
        };
    }

    public final void LJII(C2194521Anv dataSource, boolean z) {
        Intrinsics.checkNotNullParameter(dataSource, "dataSource");
        this.LJIILJJIL = dataSource;
        View view = this.LJI;
        if (view != null) {
            view.setVisibility(0);
        }
        if (z) {
            LJ(DirectToLunaType.ANCHOR);
            Lazy lazy = MusicKVUtils.LIZ;
            int iIntValue = ((Number) MusicKVUtils.LIZLLL("key_feed_guide_use_luna_card_show_count", 0)).intValue();
            int iLIZJ = LIZ().LIZJ();
            if (iLIZJ >= 0 && iLIZJ <= iIntValue) {
                return;
            }
            if (RangesKt___RangesKt.coerceAtLeast((((System.currentTimeMillis() / 1000.0f) / 3600) / 24) - ((Number) MusicKVUtils.LIZLLL("key_feed_guide_use_luna_card_last_show", Float.valueOf(0.0f))).floatValue(), 0.0f) < LIZ().LJFF()) {
                return;
            }
            sendEmptyMessageDelayed(0, LIZ().LIZLLL() * 1000);
        }
    }

    public final void LIZLLL(DirectToLunaType directType, DirectToLunaClickArea clickArea) {
        PageContext pageContextLJIILIIL;
        String id;
        MusicDiversion musicDiversion;
        String lunaSongId;
        String str;
        C2194521Anv c2194521Anv = this.LJIILJJIL;
        if (c2194521Anv == null) {
            return;
        }
        InterfaceC2193541AmL interfaceC2193541AmLLIZ = this.LIZIZ.LIZ();
        if (interfaceC2193541AmLLIZ != null) {
            pageContextLJIILIIL = interfaceC2193541AmLLIZ.LJIILIIL();
        } else {
            pageContextLJIILIIL = null;
        }
        Intrinsics.checkNotNullParameter(directType, "directType");
        Intrinsics.checkNotNullParameter(clickArea, "clickArea");
        HashMap mapLJFF = MusicLoggerUtil.LJFF(c2194521Anv, pageContextLJIILIIL);
        mapLJFF.put("direct_type", directType.getValue());
        mapLJFF.put("click_area", clickArea.getValue());
        boolean z = c2194521Anv instanceof MDLunaDataSource;
        if (z) {
            ((MDLunaDataSource) c2194521Anv).getLunaOriginData();
            id = C2193201Aln.LIZJ(c2194521Anv);
            if (id == null) {
                EnsureManager.ensureNotReachHere("Src is luna, but luna src is null");
                id = null;
            }
        } else {
            MDMediaStruct mDMediaStruct = c2194521Anv.LIZ;
            if (mDMediaStruct == null || (id = mDMediaStruct.getId()) == null) {
                if (c2194521Anv.getReallyPlayable()) {
                    EnsureManager.ensureNotReachHere("Src is Dsp, but Dsp original src is null");
                }
                id = null;
            }
        }
        if (id == null) {
            id = "";
        }
        mapLJFF.put("music_id", id);
        if (z) {
            ((MDLunaDataSource) c2194521Anv).getLunaOriginData();
            lunaSongId = C2193201Aln.LIZ(c2194521Anv);
            if (lunaSongId == null) {
                EnsureManager.ensureNotReachHere("Src is luna, but luna src is null");
                lunaSongId = "";
            }
        } else if (c2194521Anv.LIZ == null || (musicDiversion = c2194521Anv.getMusicDiversion()) == null || (lunaSongId = musicDiversion.getLunaSongId()) == null) {
            if (c2194521Anv.getReallyPlayable()) {
                EnsureManager.ensureNotReachHere("Src is Dsp, but Dsp original src is null");
            }
            lunaSongId = "";
        }
        mapLJFF.put("meta_song_id", lunaSongId);
        if (GuideUseLunaUtils.LJIL(false)) {
            str = ProfileManager.VERSION;
        } else {
            str = "0";
        }
        mapLJFF.put("is_install_luna", str);
        String strLJII = MusicLoggerUtil.LJII();
        if (strLJII != null) {
            mapLJFF.put("active_pop_status", strLJII);
        }
        mapLJFF.put("banner_type", "");
        MusicLoggerUtil.LIZJ(mapLJFF);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("dsp_to_luna_click", mapLJFF, "com.ss.android.ugc.aweme.dsp.common.utils.MusicLoggerUtil", "com.ss.android.ugc.aweme.dsp.common.utils.MusicLoggerUtil", "logDSPFeedUseLunaGuideClick", "(Lcom/ss/android/ugc/aweme/player/player/PageContext;Lcom/ss/android/ugc/aweme/dsp/playerservice/datasource/MDDataSource;Lcom/ss/android/ugc/aweme/dsp/luna/event/DirectToLunaType;Lcom/ss/android/ugc/aweme/dsp/luna/event/DirectToLunaClickArea;Lcom/ss/android/ugc/aweme/dsp/luna/event/DirectToLunaBannerType;)V", "0");
    }

    /* JADX WARN: Removed duplicated region for block: B:58:0x00aa A[PHI: r2
      0x00aa: PHI (r2v3 java.lang.String) = (r2v2 java.lang.String), (r2v5 java.lang.String), (r2v5 java.lang.String), (r2v5 java.lang.String) binds: [B:66:0x00f6, B:53:0x00a0, B:55:0x00a4, B:57:0x00a8] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJFF(com.ss.android.ugc.aweme.dsp.luna.GuideUseLunaScene r24, boolean r25, X.C2196101AqT r26) {
        /*
            Method dump skipped, instructions count: 249
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.dsp.playpage.playerview.common.MDMusicFeedGuideUseLunaController.LJFF(com.ss.android.ugc.aweme.dsp.luna.GuideUseLunaScene, boolean, X.1AqT):void");
    }
}
