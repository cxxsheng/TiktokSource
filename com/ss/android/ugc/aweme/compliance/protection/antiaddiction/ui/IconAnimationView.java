package com.ss.android.ugc.aweme.compliance.protection.antiaddiction.ui;

import X.C0HGX;
import X.C0XNL;
import X.C1540640q5L;
import X.C20540115Iu;
import X.C2246491CpY;
import X.C2310181FOb;
import X.C2310231FOg;
import X.C2310241FOh;
import X.C2339031GaQ;
import X.C2354571GzU;
import X.InterfaceC21398518hw;
import X.InterfaceC21406918jI;
import android.app.Activity;
import android.content.Context;
import android.net.Uri;
import android.os.SystemClock;
import android.util.AttributeSet;
import android.util.JsonReader;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import androidx.core.app.ComponentActivity;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.airbnb.lottie.ImageAssetDelegateOpt;
import com.airbnb.lottie.LottieAnimationView;
import com.airbnb.lottie.LottieComposition;
import com.airbnb.lottie.LottieCompositionFactory;
import com.airbnb.lottie.LottieListener;
import com.airbnb.lottie.LottieTask;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.apm.ApmAgent;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.widget.RadiusLayout;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.facebook.drawee.view.SimpleDraweeView;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.utils.ViewUtils;
import com.ss.android.ugc.aweme.compliance.protection.antiaddiction.ui.IconAnimationView;
import com.ss.android.ugc.aweme.feed.mapmode.utils.MapModeKtxKt;
import com.ss.android.ugc.aweme.lego.experiment.PageSessionHandleDelay;
import com.ss.android.ugc.aweme.live.alphaplayer.model.DataSource;
import com.ss.android.ugc.aweme.setting.CameraPositionSearchWaitTime;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import defpackage.v2;
import java.io.File;
import java.io.InputStreamReader;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.internal.ALambdaS879S0100000_48;
import kotlin.jvm.internal.ALambdaS881S0100000_50;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes47.dex */
public final class IconAnimationView extends FrameLayout {
    public final String a;
    public final View b;
    public final RadiusLayout c;
    public final SimpleDraweeView d;
    public final LottieAnimationView e;
    public final FrameLayout f;
    public C2354571GzU g;
    public boolean h;
    public C2310231FOg i;
    public final Lazy j;
    public volatile boolean k;

    private final C1540640q5L getGeckoResLoader() {
        return (C1540640q5L) this.j.getValue();
    }

    public final void LIZJ() {
        MapModeKtxKt.runOnUiThread(this, 0L, new ALambdaS881S0100000_50(this, 199));
    }

    public final void LIZIZ() {
        Unit unit;
        try {
            ALog.i(this.a, "release existed: " + this.g);
            C2354571GzU c2354571GzU = this.g;
            if (c2354571GzU != null) {
                c2354571GzU.LIZJ(this.f);
            }
            C2354571GzU c2354571GzU2 = this.g;
            if (c2354571GzU2 != null) {
                c2354571GzU2.release();
                unit = Unit.INSTANCE;
            } else {
                unit = null;
            }
            Result.m1866constructorimpl(unit);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.com6.pro1.ant.ui.ico", "relexi5pla", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
        }
        this.g = null;
    }

    public static void LIZ(int i) {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("alpha_player_play_status", i);
            ApmAgent.monitorEvent("compliance_common", jSONObject, null, null);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com6.pro1.ant.ui.ico", "moalpplasta", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(super.onTouchEvent(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, this);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com6.pro1.ant.ui.ico", "com_ss_android_ugc_aweme_compliance_protection_antiaddiction_ui_IconAnimationView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public final boolean LJ(String str) {
        String strLIZIZ;
        C2310231FOg c2310231FOg = this.i;
        C2310231FOg c2310231FOg2 = null;
        if (c2310231FOg == null) {
            Intrinsics.throwUninitializedPropertyAccessException("data");
            c2310231FOg = null;
        }
        String str2 = c2310231FOg.LJFF;
        if (str2 == null || str2.length() == 0) {
            return false;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append(str);
        sb.append(File.separator);
        C2310231FOg c2310231FOg3 = this.i;
        if (c2310231FOg3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("data");
        } else {
            c2310231FOg2 = c2310231FOg3;
        }
        sb.append(c2310231FOg2.LJFF);
        String strRelease = StringBuilderCache.release(sb);
        if (!C2246491CpY.LIZ(getGeckoResLoader(), strRelease) || (strLIZIZ = C2246491CpY.LIZIZ(getGeckoResLoader(), strRelease)) == null || strLIZIZ.length() == 0) {
            return false;
        }
        this.d.setImageURI(Uri.fromFile(new File(strLIZIZ)));
        return true;
    }

    public final boolean LIZLLL(String str) {
        C2310231FOg c2310231FOg = this.i;
        C2310231FOg c2310231FOg2 = null;
        if (c2310231FOg == null) {
            Intrinsics.throwUninitializedPropertyAccessException("data");
            c2310231FOg = null;
        }
        String str2 = c2310231FOg.LJ;
        if (str2 == null || str2.length() == 0) {
            return false;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append(str);
        String str3 = File.separator;
        sb.append(str3);
        C2310231FOg c2310231FOg3 = this.i;
        if (c2310231FOg3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("data");
        } else {
            c2310231FOg2 = c2310231FOg3;
        }
        sb.append(c2310231FOg2.LJ);
        String strRelease = StringBuilderCache.release(sb);
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append(strRelease);
        sb2.append(str3);
        sb2.append("lottie.json");
        String strRelease2 = StringBuilderCache.release(sb2);
        if (!C2246491CpY.LIZ(getGeckoResLoader(), strRelease2)) {
            return false;
        }
        try {
            final String strLIZIZ = C2246491CpY.LIZIZ(getGeckoResLoader(), strRelease);
            if (strLIZIZ == null || strLIZIZ.length() == 0) {
                return false;
            }
            LottieTask<LottieComposition> lottieTaskFromJsonReader = LottieCompositionFactory.fromJsonReader(new JsonReader(new InputStreamReader(getGeckoResLoader().LIZ.LJ(strRelease2))), strRelease2);
            lottieTaskFromJsonReader.addListener(new LottieListener() { // from class: X.0zXX
                @Override // com.airbnb.lottie.LottieListener
                public final void onResult(Object obj) {
                    this.LIZ.e.setComposition((LottieComposition) obj);
                    this.LIZ.e.setImageAssetDelegate(new ImageAssetDelegateOpt(strLIZIZ) { // from class: X.0zXU
                        public final String a;

                        @Override // com.airbnb.lottie.ImageAssetDelegateOpt
                        public final boolean forbidBitmapCopy() {
                            return true;
                        }

                        {
                            Intrinsics.checkNotNullParameter(lottieJsonDir, "lottieJsonDir");
                            this.a = lottieJsonDir;
                        }

                        /* JADX WARN: Removed duplicated region for block: B:44:0x00b7  */
                        @Override // com.airbnb.lottie.ImageAssetDelegate
                        /*
                            Code decompiled incorrectly, please refer to instructions dump.
                            To view partially-correct add '--show-bad-code' argument
                        */
                        public final android.graphics.Bitmap fetchBitmap(com.airbnb.lottie.LottieImageAsset r9) {
                            /*
                                r8 = this;
                                r3 = 0
                                if (r9 != 0) goto L4
                                return r3
                            L4:
                                android.graphics.BitmapFactory$Options r4 = new android.graphics.BitmapFactory$Options
                                r4.<init>()
                                r6 = 1
                                r4.inScaled = r6
                                r0 = 160(0xa0, float:2.24E-43)
                                r4.inDensity = r0
                                X.1HgY r0 = X.C2368421Hgj.LIZJ
                                boolean r0 = r0.LIZ
                                if (r0 == 0) goto L1d
                                boolean r0 = r9.canDownSampleBitmap
                                if (r0 == 0) goto L1d
                                r0 = 2
                                r4.inSampleSize = r0
                            L1d:
                                java.lang.StringBuilder r2 = com.bytedance.memoryx.StringBuilderCache.get()     // Catch: java.lang.Exception -> L45
                                java.lang.String r0 = r8.a     // Catch: java.lang.Exception -> L45
                                r2.append(r0)     // Catch: java.lang.Exception -> L45
                                java.lang.String r1 = java.io.File.separator     // Catch: java.lang.Exception -> L45
                                r2.append(r1)     // Catch: java.lang.Exception -> L45
                                java.lang.String r0 = r9.getDirName()     // Catch: java.lang.Exception -> L45
                                r2.append(r0)     // Catch: java.lang.Exception -> L45
                                r2.append(r1)     // Catch: java.lang.Exception -> L45
                                java.lang.String r0 = r9.getFileName()     // Catch: java.lang.Exception -> L45
                                r2.append(r0)     // Catch: java.lang.Exception -> L45
                                java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r2)     // Catch: java.lang.Exception -> L45
                                android.graphics.Bitmap r3 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_decodeFile(r0, r4)     // Catch: java.lang.Exception -> L45
                                goto L51
                            L45:
                                r5 = move-exception
                                java.lang.String r4 = "java/lang/Exception"
                                java.lang.String r2 = "1"
                                java.lang.String r1 = "c.s.a.u.aw.f.pla1.bu.mai1.configurableicon.SimpleDelegate"
                                java.lang.String r0 = "fetbit"
                                com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r5, r1, r0, r4, r2)
                            L51:
                                X.1HgY r1 = X.C2368421Hgj.LIZJ
                                boolean r0 = r1.LIZ
                                if (r0 == 0) goto Ld2
                                int r4 = r9.getWidth()
                                int r5 = r9.getHeight()
                                if (r3 == 0) goto Ld2
                                if (r4 <= 0) goto Ld2
                                if (r5 <= 0) goto Ld2
                                boolean r0 = r1.LJFF
                                java.lang.String r7 = "createScaledBitmap(...)"
                                if (r0 == 0) goto Lba
                                boolean r0 = X.C2367691HfY.LIZIZ()
                                if (r0 == 0) goto Lb7
                                int r2 = r9.getWidth()
                                int r1 = r9.getHeight()
                                r0 = 32
                                if (r2 < r0) goto Lb7
                                if (r1 < r0) goto Lb7
                                int r2 = r4 / 2
                                int r1 = r5 / 2
                            L83:
                                int r0 = r3.getWidth()
                                if (r0 > r2) goto Lac
                                int r0 = r3.getHeight()
                                if (r0 > r1) goto Lac
                                r1 = r3
                            L90:
                                int r0 = r1.getWidth()
                                if (r0 < r4) goto L9c
                                int r0 = r1.getHeight()
                                if (r0 >= r5) goto L9e
                            L9c:
                                r9.bitmapHasBeenOptMemory = r6
                            L9e:
                                boolean r0 = X.C2368421Hgj.LIZ
                                if (r0 == 0) goto Lab
                                int r0 = r3.getWidth()
                                if (r0 != r4) goto Lab
                                r3.getHeight()
                            Lab:
                                return r1
                            Lac:
                                android.graphics.Bitmap r1 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_createScaledBitmap(r3, r2, r1, r6)
                                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r7)
                                r3.recycle()
                                goto L90
                            Lb7:
                                r2 = r4
                                r1 = r5
                                goto L83
                            Lba:
                                int r0 = r3.getWidth()
                                if (r0 != r4) goto Lc7
                                int r0 = r3.getHeight()
                                if (r0 != r5) goto Lc7
                                return r3
                            Lc7:
                                android.graphics.Bitmap r0 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_createScaledBitmap(r3, r4, r5, r6)
                                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r0, r7)
                                r3.recycle()
                                return r0
                            Ld2:
                                return r3
                            */
                            throw new UnsupportedOperationException("Method not decompiled: X.C1904050zXU.fetchBitmap(com.airbnb.lottie.LottieImageAsset):android.graphics.Bitmap");
                        }
                    });
                    this.LIZ.e.setRepeatCount(0);
                    this.LIZ.e.playAnimation();
                }
            });
            lottieTaskFromJsonReader.addFailureListener(new LottieListener() { // from class: X.1FOf
                @Override // com.airbnb.lottie.LottieListener
                public final void onResult(Object obj) {
                    this.LIZ.LIZJ();
                }
            });
            return true;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.com6.pro1.ant.ui.ico", "trslot", "java/lang/Throwable", ProfileManager.VERSION);
            LIZJ();
            return true;
        }
    }

    public final void setData(C2310231FOg model) {
        String str;
        String strRelease;
        Intrinsics.checkNotNullParameter(model, "model");
        this.i = model;
        C2310231FOg c2310231FOg = null;
        try {
            float[] fArr = model.LIZIZ;
            if (fArr != null && fArr.length == 4) {
                this.c.LJIIIIZZ(fArr[0], fArr[1], fArr[2], fArr[3]);
            }
            C2310231FOg c2310231FOg2 = this.i;
            if (c2310231FOg2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("data");
            } else {
                c2310231FOg = c2310231FOg2;
            }
            str = c2310231FOg.LIZJ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append(str);
            sb.append(File.separator);
            strRelease = StringBuilderCache.release(sb);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com6.pro1.ant.ui.ico", "s", "java/lang/Exception", ProfileManager.VERSION);
            String str2 = this.a;
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("show error:");
            sb2.append(e);
            ALog.e(str2, StringBuilderCache.release(sb2));
        }
        if (str != null && str.length() != 0 && C2246491CpY.LIZ(getGeckoResLoader(), strRelease)) {
            C2246491CpY.LIZIZ(getGeckoResLoader(), strRelease);
            if (LJFF(str)) {
                ALog.i(this.a, "show alpha player");
                return;
            }
            if (LIZLLL(str)) {
                ALog.i(this.a, "show lottie");
                return;
            }
            if (LJ(str)) {
                ALog.i(this.a, "show remote img");
                return;
            }
            LIZJ();
            return;
        }
        LIZJ();
    }

    public final boolean LJFF(String str) {
        ComponentActivity componentActivity;
        String strLIZIZ;
        C2310181FOb c2310181FOb;
        C2310231FOg c2310231FOg = this.i;
        C2354571GzU c2354571GzU = null;
        if (c2310231FOg == null) {
            Intrinsics.throwUninitializedPropertyAccessException("data");
            c2310231FOg = null;
        }
        String str2 = c2310231FOg.LIZLLL;
        if (str2 == null || str2.length() == 0) {
            return false;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append(str);
        String str3 = File.separator;
        sb.append(str3);
        C2310231FOg c2310231FOg2 = this.i;
        if (c2310231FOg2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("data");
            c2310231FOg2 = null;
        }
        sb.append(c2310231FOg2.LIZLLL);
        String strRelease = StringBuilderCache.release(sb);
        if (!C2246491CpY.LIZ(getGeckoResLoader(), strRelease)) {
            return false;
        }
        Activity activity = ViewUtils.getActivity(getContext());
        if (!(activity instanceof FragmentActivity) || (componentActivity = (ComponentActivity) activity) == null || (strLIZIZ = C2246491CpY.LIZIZ(getGeckoResLoader(), strRelease)) == null || strLIZIZ.length() == 0) {
            return false;
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append(strLIZIZ);
        sb2.append(str3);
        sb2.append("config.json");
        String strRelease2 = StringBuilderCache.release(sb2);
        this.k = false;
        this.d.setVisibility(8);
        MapModeKtxKt.runOnUiThread(this, PageSessionHandleDelay.DEFAULT, new ALambdaS881S0100000_50(this, CameraPositionSearchWaitTime.DEFAULT));
        final long jElapsedRealtime = SystemClock.elapsedRealtime();
        Context context = getContext();
        FrameLayout frameLayout = this.f;
        Runnable runnable = new Runnable() { // from class: X.1FOe
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                ALog.e(this.a.a, "play error");
                this.a.LIZJ();
                this.a.getClass();
                IconAnimationView.LIZ(3);
            }
        };
        try {
            C2339031GaQ c2339031GaQ = new C2339031GaQ();
            c2339031GaQ.LIZ = context;
            c2339031GaQ.LIZIZ = componentActivity;
            C2354571GzU c2354571GzULIZ = C20540115Iu.LIZ(c2339031GaQ, context);
            c2354571GzULIZ.LIZ(frameLayout);
            String strLIZ = C0HGX.LIZ(strRelease2);
            if (strLIZ == null || strLIZ.isEmpty() || (c2310181FOb = (C2310181FOb) C2310241FOh.LIZ.fromJson(strLIZ, C2310181FOb.class)) == null) {
                runnable.run();
            } else {
                DataSource dataSource = new DataSource();
                dataSource.setAutoRelease(false);
                if (c2310181FOb.LIZ != null) {
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append(strLIZIZ);
                    sb3.append(str3);
                    sb3.append(c2310181FOb.LIZ.LIZ);
                    DataSource.DataInfo dataInfo = new DataSource.DataInfo(StringBuilderCache.release(sb3));
                    dataInfo.setScaleType(c2310181FOb.LIZ.LIZIZ);
                    dataInfo.setVersion(c2310181FOb.LIZ.LIZJ);
                    dataInfo.setVideoWidth(c2310181FOb.LIZ.LJI);
                    dataInfo.setVideoHeight(c2310181FOb.LIZ.LJII);
                    dataInfo.setActualWidth(c2310181FOb.LIZ.LJ);
                    dataInfo.setActualHeight(c2310181FOb.LIZ.LJFF);
                    dataInfo.setAlphaArea(c2310181FOb.LIZ.LJIIIIZZ);
                    dataInfo.setRgbArea(c2310181FOb.LIZ.LJIIIZ);
                    dataSource.setPortraitDataInfo(dataInfo);
                }
                if (c2310181FOb.LIZIZ != null) {
                    StringBuilder sb4 = StringBuilderCache.get();
                    sb4.append(strLIZIZ);
                    sb4.append(str3);
                    sb4.append(c2310181FOb.LIZIZ.LIZ);
                    DataSource.DataInfo dataInfo2 = new DataSource.DataInfo(StringBuilderCache.release(sb4));
                    dataInfo2.setScaleType(c2310181FOb.LIZIZ.LIZIZ);
                    dataInfo2.setVersion(c2310181FOb.LIZIZ.LIZJ);
                    dataInfo2.setVideoWidth(c2310181FOb.LIZIZ.LJI);
                    dataInfo2.setVideoHeight(c2310181FOb.LIZIZ.LJII);
                    dataInfo2.setActualWidth(c2310181FOb.LIZIZ.LJ);
                    dataInfo2.setActualHeight(c2310181FOb.LIZIZ.LJFF);
                    dataInfo2.setAlphaArea(c2310181FOb.LIZIZ.LJIIIIZZ);
                    dataInfo2.setRgbArea(c2310181FOb.LIZIZ.LJIIIZ);
                    dataSource.setLandscapeDataInfo(dataInfo2);
                }
                c2354571GzULIZ.LJII(dataSource, true);
            }
            c2354571GzU = c2354571GzULIZ;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com6.pro1.ant.ui.uti.alp.alp2", "pl", "java/lang/Exception", ProfileManager.VERSION);
            runnable.run();
        }
        this.g = c2354571GzU;
        if (c2354571GzU != null) {
            c2354571GzU.LJIIZILJ(new InterfaceC21398518hw() { // from class: X.14QZ
                @Override // X.InterfaceC21398518hw
                public final void LIZJ() throws JSONException {
                    this.LIZ.k = true;
                    long jElapsedRealtime2 = SystemClock.elapsedRealtime() - jElapsedRealtime;
                    this.LIZ.getClass();
                    try {
                        JSONObject jSONObject = new JSONObject();
                        jSONObject.put("alpha_player_cost", jElapsedRealtime2);
                        ApmAgent.monitorEvent("compliance_common", null, jSONObject, null);
                    } catch (Exception e2) {
                        CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.com6.pro1.ant.ui.ico", "moalpplacos", "java/lang/Exception", ProfileManager.VERSION);
                    }
                }
            });
        }
        C2354571GzU c2354571GzU2 = this.g;
        if (c2354571GzU2 != null) {
            c2354571GzU2.LIZIZ(new InterfaceC21406918jI() { // from class: X.1FOd
                @Override // X.InterfaceC21406918jI
                public final /* synthetic */ void LIZJ(Map map) {
                }

                @Override // X.InterfaceC21406918jI
                public final void LIZIZ(Exception exc, String str4) {
                    String str5 = this.LIZ.a;
                    StringBuilder sb5 = StringBuilderCache.get();
                    sb5.append("monitorInit error: ");
                    sb5.append(exc);
                    ALog.e(str5, StringBuilderCache.release(sb5));
                    this.LIZ.LIZJ();
                    this.LIZ.getClass();
                    IconAnimationView.LIZ(2);
                }

                @Override // X.InterfaceC21406918jI
                public final void LIZ(int i, int i2, String str4, String str5, boolean z) {
                    if (!z) {
                        String str6 = this.LIZ.a;
                        StringBuilder sb5 = StringBuilderCache.get();
                        sb5.append("monitor error: ");
                        sb5.append(str5);
                        ALog.e(str6, StringBuilderCache.release(sb5));
                        this.LIZ.LIZJ();
                    }
                    IconAnimationView iconAnimationView = this.LIZ;
                    int i3 = !z ? 1 : 0;
                    iconAnimationView.getClass();
                    IconAnimationView.LIZ(i3);
                }
            });
        }
        return true;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public IconAnimationView(Context context, AttributeSet attributeSet) throws Throwable {
        super(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        this.a = "IconAnimationView";
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(context), R.layout.__res_0x7f0d0a83, this, true);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "inflate(...)");
        this.b = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.vcf);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        this.c = (RadiusLayout) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.image_view);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
        this.d = (SimpleDraweeView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.lottie_view);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, "findViewById(...)");
        this.e = (LottieAnimationView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.video_view);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4, "findViewById(...)");
        this.f = (FrameLayout) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4;
        this.j = LazyKt__LazyJVMKt.lazy(new ALambdaS879S0100000_48(context, 83));
    }
}
