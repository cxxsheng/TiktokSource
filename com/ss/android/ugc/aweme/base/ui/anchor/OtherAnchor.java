package com.ss.android.ugc.aweme.base.ui.anchor;

import X.C085A;
import X.C0Y0O;
import X.C1007470cDO;
import X.C1027220cjF;
import X.C1544500qBZ;
import X.C1637570sbg;
import X.C1673550tXi;
import X.C16B6;
import X.C18DY;
import X.C193I;
import X.C1IUN;
import X.C21562719Kc;
import X.C21563119Kg;
import X.C930390aD4;
import X.C945080aal;
import X.CountDownTimerC21562919Ke;
import Y.AConsumerS126S0100000_39;
import Y.AOSubscribeS25S2100000_22;
import Y.AOSubscribeS87S1100000_22;
import Y.AObjectS181S0100000_44;
import Y.AObjectS95S0200000_44;
import android.app.Activity;
import android.content.Context;
import android.content.res.Resources;
import android.net.Uri;
import android.os.SystemClock;
import android.text.TextUtils;
import android.util.SparseArray;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.lifecycle.MutableLiveData;
import com.GlobalProxyLancet;
import com.byted.cast.common.CommonOptionConstants;
import com.bytedance.android.gamecp.base.core.service.IGameCPService;
import com.bytedance.android.gamecp.base.core.service.depend.GameRelatePackageSource;
import com.bytedance.android.gamecp.base.core.service.depend.PlatformSupportPkg;
import com.bytedance.android.gamecp_business_api.GameCPManager;
import com.bytedance.android.live.core.utils.rxutils.RxUtil;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.android.base.runtime.depend.IAppLogDepend;
import com.bytedance.ies.bullet.service.base.IPreLoadServiceKt;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.ies.ugc.aweme.photos.service.PhotosService;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.JSONArrayProtectorUtils;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.scene.Scene;
import com.bytedance.ugc.glue.monitor.UGCMonitor;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.ad.log.AdAppendLogUtils;
import com.ss.android.ugc.aweme.base.ui.RemoteImageView;
import com.ss.android.ugc.aweme.base.ui.anchor.OtherAnchor;
import com.ss.android.ugc.aweme.commercialize.anchor.AnchorBusinessType;
import com.ss.android.ugc.aweme.commercialize.model.AdEventData;
import com.ss.android.ugc.aweme.commercialize.service.ISendTrackService;
import com.ss.android.ugc.aweme.commercialize.utils.AwemeAdRankUtilsKt;
import com.ss.android.ugc.aweme.commercialize.utils.CommonAdDataBaseUtils;
import com.ss.android.ugc.aweme.feed.feedplayerctrl.IFeedPlayerCtrlService;
import com.ss.android.ugc.aweme.feed.model.AnchorInfo;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAd;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAdExtensions;
import com.ss.android.ugc.aweme.feed.model.Video;
import com.ss.android.ugc.aweme.feed.plato.business.mlvideo.playermode.service.FeedPlayerCtrlServiceImpl;
import com.ss.android.ugc.aweme.feed.quick.uimodule.QUIModuleBusinessScene;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QArchLiveData;
import com.ss.android.ugc.aweme.miniapp_api.BdpApiUtils;
import com.ss.android.ugc.aweme.opensdk.model.OpenPlatformAnchorExtra;
import com.ss.android.ugc.aweme.search.ParamsBundle;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackContextCarrier;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import com.ss.aweme.paas.CallResult;
import com.ss.aweme.paas.CallScope;
import com.xiaomi.mipush.sdk.Constants;
import com.xiaomi.mipush.sdk.MiPushMessage;
import io.reactivex.Observable;
import io.reactivex.disposables.Disposable;
import io.reactivex.functions.BiFunction;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Deprecated;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.IntIterator;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.functions.Function5;
import kotlin.jvm.functions.Function6;
import kotlin.jvm.internal.AFLambdaS435S0000000_22;
import kotlin.jvm.internal.ALambdaS134S1100000_8;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.ranges.RangesKt___RangesKt;
import kotlin.text.StringsKt__StringNumberConversionsKt;
import kotlin.text.StringsKt__StringsJVMKt;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

@Deprecated(message = "迁移至锚点中台新框架")
/* loaded from: classes40.dex */
public final class OtherAnchor extends BaseAnimateAnchor {
    public static final int[] C1 = {10009, 10018, 10021, 10024, 10026};
    public static final int[] H1 = {10009, 10026};
    public static final int[] L1 = {10008, 10016, 10017, 10023, 10010, 10021, 10009, 10018, 10026, CommonOptionConstants.OPTION_SET_FILE_LOG_ENABLED, 10024};
    public final Activity F;
    public final String G;
    public final Function6<Activity, String, String, String, String, String, Boolean> H;
    public long H0;
    public HashMap<String, String> I;

    /* renamed from: J, reason: collision with root package name */
    public long f8676J;
    public C1673550tXi K;
    public boolean L;
    public boolean L0;
    public JSONArray M;
    public Integer N;

    /* renamed from: O, reason: collision with root package name */
    public Integer f8677O;
    public TextView P;
    public boolean P0;
    public TextView Q;
    public boolean R;
    public long S;
    public boolean T;
    public boolean U;
    public String V;
    public final TransmitHandler V0;
    public int W;

    /* renamed from: X, reason: collision with root package name */
    public boolean f8678X;

    /* renamed from: Y, reason: collision with root package name */
    public OpenPlatformAnchorExtra.SubTitleStruct f8679Y;
    public C21563119Kg Z;
    public final AObjectS181S0100000_44 b1;
    public final AObjectS95S0200000_44 g1;
    public final AObjectS181S0100000_44 p1;
    public final int u1;
    public final int v1;
    public final int x1;
    public Disposable y1;

    /* JADX WARN: Removed duplicated region for block: B:354:0x0628  */
    /* JADX WARN: Removed duplicated region for block: B:385:0x0684  */
    /* JADX WARN: Removed duplicated region for block: B:386:0x0685  */
    /* JADX WARN: Removed duplicated region for block: B:390:0x0692 A[Catch: all -> 0x06c6, TryCatch #1 {all -> 0x06c6, blocks: (B:369:0x064e, B:371:0x0654, B:373:0x065a, B:376:0x0662, B:378:0x066d, B:380:0x0675, B:381:0x067b, B:387:0x0687, B:388:0x068d, B:390:0x0692), top: B:505:0x064e }] */
    /* JADX WARN: Removed duplicated region for block: B:398:0x06a8  */
    /* JADX WARN: Removed duplicated region for block: B:401:0x06ac A[PHI: r1 r11
      0x06ac: PHI (r1v25 java.lang.String) = (r1v22 java.lang.String), (r1v26 java.lang.String) binds: [B:400:0x06aa, B:395:0x06a1] A[DONT_GENERATE, DONT_INLINE]
      0x06ac: PHI (r11v7 org.json.JSONArray) = (r11v5 org.json.JSONArray), (r11v8 org.json.JSONArray) binds: [B:400:0x06aa, B:395:0x06a1] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:402:0x06ae A[PHI: r1
      0x06ae: PHI (r1v24 java.lang.String) = (r1v22 java.lang.String), (r1v25 java.lang.String) binds: [B:400:0x06aa, B:404:0x06b5] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:405:0x06b7 A[Catch: all -> 0x06c8, TryCatch #2 {all -> 0x06c8, blocks: (B:403:0x06b0, B:406:0x06bb, B:405:0x06b7), top: B:507:0x06b0 }] */
    /* JADX WARN: Removed duplicated region for block: B:452:0x0773  */
    /* JADX WARN: Removed duplicated region for block: B:461:0x078e  */
    /* JADX WARN: Removed duplicated region for block: B:468:0x079f  */
    /* JADX WARN: Removed duplicated region for block: B:474:0x07b7  */
    /* JADX WARN: Removed duplicated region for block: B:481:0x07d1  */
    /* JADX WARN: Removed duplicated region for block: B:485:0x07dd A[Catch: all -> 0x082a, TryCatch #3 {all -> 0x082a, blocks: (B:483:0x07d7, B:485:0x07dd, B:487:0x07e3, B:490:0x07eb, B:492:0x07fc, B:494:0x0802, B:496:0x0810, B:497:0x081a, B:498:0x0820), top: B:509:0x07d7 }] */
    /* JADX WARN: Removed duplicated region for block: B:489:0x07e9  */
    /* JADX WARN: Removed duplicated region for block: B:496:0x0810 A[Catch: all -> 0x082a, TryCatch #3 {all -> 0x082a, blocks: (B:483:0x07d7, B:485:0x07dd, B:487:0x07e3, B:490:0x07eb, B:492:0x07fc, B:494:0x0802, B:496:0x0810, B:497:0x081a, B:498:0x0820), top: B:509:0x07d7 }] */
    /* JADX WARN: Removed duplicated region for block: B:499:0x0827  */
    /* JADX WARN: Removed duplicated region for block: B:511:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LJJL(com.ss.android.ugc.aweme.base.ui.anchor.OtherAnchor r16, java.lang.String r17, java.lang.Integer r18, X.C18DY r19, int r20) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 2112
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.base.ui.anchor.OtherAnchor.LJJL(com.ss.android.ugc.aweme.base.ui.anchor.OtherAnchor, java.lang.String, java.lang.Integer, X.18DY, int):void");
    }

    public final void LJJJJZI() throws JSONException {
        this.P0 = true;
        if (this.L0) {
            LJJL(this, "anchor_entrance_real_show", null, null, 6);
        }
    }

    public final String LJJJ() {
        QUIModuleBusinessScene qUIModuleBusinessScene;
        C16B6 c16b6 = this.o;
        if (c16b6 != null) {
            qUIModuleBusinessScene = c16b6.LIZ;
        } else {
            qUIModuleBusinessScene = null;
        }
        if (qUIModuleBusinessScene == QUIModuleBusinessScene.COMMENT) {
            return "click_comment";
        }
        return "click_label";
    }

    public final boolean LJJJJ() {
        AnchorInfo anchorInfo;
        Aweme aweme = this.l;
        if (aweme == null || (anchorInfo = aweme.getAnchorInfo()) == null) {
            return false;
        }
        Integer type = anchorInfo.getType();
        int type2 = AnchorBusinessType.GAME_PROMOTE_ANCHOR.getTYPE();
        if (type == null || type.intValue() != type2) {
            return false;
        }
        return true;
    }

    public final boolean LJJLIIIJL() {
        AwemeRawAd awemeRawAdLIZIZ;
        Aweme aweme = this.l;
        if ((aweme != null && (awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(aweme)) != null && awemeRawAdLIZIZ.getStock_type() == 1) || CommonAdDataBaseUtils.LJJJJ(this.l)) {
            return true;
        }
        return false;
    }

    @Override // com.ss.android.ugc.aweme.base.ui.anchor.BaseFeedsAnchor, X.InterfaceC21598119Xs
    public final void LJIIJJI() {
        C21563119Kg c21563119Kg = this.Z;
        if (c21563119Kg != null) {
            c21563119Kg.LIZ();
            if (c21563119Kg.LIZLLL > 0) {
                TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
                QmiHandler.setName2(transmitHandler, "CustomCountDownTimer_resume_handler");
                c21563119Kg.LJ = transmitHandler;
                CountDownTimerC21562919Ke countDownTimerC21562919Ke = new CountDownTimerC21562919Ke(c21563119Kg.LIZLLL, c21563119Kg);
                CallbackContextCarrier.captureAndSet(countDownTimerC21562919Ke);
                c21563119Kg.LIZIZ = countDownTimerC21562919Ke.start();
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.base.ui.anchor.BaseAnimateAnchor
    public final int LJJIFFI() {
        AnchorInfo anchorInfo;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        Aweme aweme = this.l;
        if (aweme == null || (anchorInfo = aweme.getAnchorInfo()) == null) {
            return 0;
        }
        Integer type = anchorInfo.getType();
        int type2 = AnchorBusinessType.GAME_PROMOTE_ANCHOR.getTYPE();
        if (type == null || type.intValue() != type2 || (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.a, R.id.ann)) == null) {
            return 0;
        }
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.getWidth();
    }

    @Override // com.ss.android.ugc.aweme.base.ui.anchor.BaseAnimateAnchor
    public final boolean LJJIIJ() {
        AnchorInfo anchorInfo;
        QUIModuleBusinessScene qUIModuleBusinessScene;
        Aweme aweme = this.l;
        if (aweme != null && (anchorInfo = aweme.getAnchorInfo()) != null) {
            Integer type = anchorInfo.getType();
            int type2 = AnchorBusinessType.GAME_PROMOTE_ANCHOR.getTYPE();
            if (type != null && type.intValue() == type2) {
                C16B6 c16b6 = this.o;
                if (c16b6 != null) {
                    qUIModuleBusinessScene = c16b6.LIZ;
                } else {
                    qUIModuleBusinessScene = null;
                }
                if (qUIModuleBusinessScene == QUIModuleBusinessScene.COMMENT) {
                    return false;
                }
            }
        }
        return true;
    }

    public final void LJJIJLIJ() {
        if (this.E.has("tags")) {
            this.M = this.E.optJSONArray("tags");
        }
        if (this.E.has("tag_expose_delay")) {
            this.N = Integer.valueOf(this.E.optInt("tag_expose_delay"));
        }
        if (this.E.has("tag_style")) {
            this.f8677O = Integer.valueOf(this.E.optInt("tag_style"));
        }
    }

    public final boolean LJJLIIIJJIZ() {
        String extra;
        AnchorInfo anchorInfo;
        try {
            Aweme aweme = this.l;
            if (aweme == null || (anchorInfo = aweme.getAnchorInfo()) == null || (extra = anchorInfo.getExtra()) == null) {
                extra = "{}";
            }
            return new JSONObject(extra).optBoolean("should_ad_track", false);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ba.ui.an.ot", "shoadtra", "java/lang/Exception", ProfileManager.VERSION);
            return false;
        }
    }

    public final void onBindCommonEvent() {
        this.a.setVisibility(0);
        this.M = null;
        this.N = null;
        this.f8677O = null;
        try {
            if (this.v != QUIModuleBusinessScene.FEED_PLAYER_CTRL) {
                LJJIJLIJ();
            }
            Result.m1866constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.ba.ui.an.ot", "obicome", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
        }
        LJJJJLL();
    }

    public final void onSelectCommonEvent() {
        Video video;
        int iIntValue;
        super.LIZLLL();
        Aweme aweme = this.l;
        if (aweme != null && (video = aweme.getVideo()) != null) {
            int duration = video.getDuration();
            Integer num = this.N;
            if (num != null && (iIntValue = num.intValue()) > 0) {
                registerTask(duration, new Runnable() { // from class: X.19Kb
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() throws Resources.NotFoundException {
                        AnchorInfo anchorInfo;
                        JSONArray jSONArray;
                        List<String> stringList;
                        AnchorInfo anchorInfo2;
                        Integer type;
                        final OtherAnchor otherAnchor = this.a;
                        otherAnchor.getClass();
                        otherAnchor.S = SystemClock.elapsedRealtime() - otherAnchor.H0;
                        String strOptString = null;
                        if (otherAnchor.LJJLIIIJL()) {
                            otherAnchor = otherAnchor;
                            OtherAnchor.LJJJJZ(otherAnchor, "othershow", new C18DY(null, "second_text", null, 5), null, null, 12);
                        }
                        Aweme aweme2 = otherAnchor.l;
                        if (aweme2 != null && (anchorInfo2 = aweme2.getAnchorInfo()) != null && (type = anchorInfo2.getType()) != null) {
                            if (ArraysKt___ArraysKt.contains(OtherAnchor.C1, type.intValue())) {
                                type.intValue();
                                otherAnchor.LJJJLZIJ("anchor_second_line_show");
                            }
                        }
                        JSONArray jSONArray2 = otherAnchor.M;
                        if (jSONArray2 != null) {
                            Integer num2 = otherAnchor.f8677O;
                            if (num2 != null) {
                                num2.intValue();
                            }
                            otherAnchor.j.setVisibility(0);
                            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(otherAnchor.a, R.id.tsr);
                            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
                                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setVisibility(8);
                            }
                            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(otherAnchor.a, R.id.t_v);
                            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 != null) {
                                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2.setVisibility(0);
                            }
                            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(otherAnchor.a, R.id.divider);
                            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 != null) {
                                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3.setVisibility(8);
                            }
                            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(otherAnchor.a, R.id.e_4_res_0x7f0a263d);
                            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 != null) {
                                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4.setVisibility(8);
                            }
                            otherAnchor.P = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(otherAnchor.a, R.id.dmj);
                            final TextView textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(otherAnchor.a, R.id.l_3_res_0x7f0a52a5);
                            otherAnchor.Q = textView;
                            final TextView textView2 = otherAnchor.P;
                            if (textView2 != null && textView != null && jSONArray2.length() != 0) {
                                textView2.setVisibility(0);
                                ViewParent viewParent = otherAnchor.a;
                                if (viewParent instanceof View.OnClickListener) {
                                    TextView textView3 = otherAnchor.P;
                                    if (textView3 != null) {
                                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(textView3, (View.OnClickListener) viewParent);
                                    }
                                    TextView textView4 = otherAnchor.Q;
                                    if (textView4 != null) {
                                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(textView4, (View.OnClickListener) viewParent);
                                    }
                                }
                                String strOptString2 = jSONArray2.optString(0);
                                if (jSONArray2.length() > 1) {
                                    strOptString = jSONArray2.optString(1);
                                }
                                Aweme aweme3 = otherAnchor.l;
                                if (aweme3 != null && (anchorInfo = aweme3.getAnchorInfo()) != null) {
                                    Integer type2 = anchorInfo.getType();
                                    int type3 = AnchorBusinessType.PRIVATE_GAME_ANCHOR.getTYPE();
                                    if (type2 != null && type2.intValue() == type3 && (jSONArray = otherAnchor.M) != null && (stringList = IPreLoadServiceKt.toStringList(jSONArray)) != null) {
                                        final int iOptInt = otherAnchor.E.optInt("tag_loop_interval", 0);
                                        int size = stringList.size();
                                        if (iOptInt >= 2 && size >= 3) {
                                            int iOptInt2 = otherAnchor.E.optInt("tag_loop_delay", 0);
                                            if (size % 2 != 0) {
                                                int i = size - 2;
                                                stringList.add(i, stringList.get(i));
                                            }
                                            final ArrayList arrayList = new ArrayList();
                                            Iterator<Integer> it = RangesKt___RangesKt.step(RangesKt___RangesKt.until(0, size), 2).iterator();
                                            while (it.hasNext()) {
                                                int iNextInt = ((IntIterator) it).nextInt();
                                                arrayList.add(stringList.subList(iNextInt, iNextInt + 2));
                                            }
                                            final Ref.IntRef intRef = new Ref.IntRef();
                                            intRef.element = 1;
                                            otherAnchor.V0.postDelayed(new Runnable() { // from class: X.0K3v
                                                public CallbackRunnable _d_p;

                                                @Override // java.lang.Runnable
                                                public final void run() throws Resources.NotFoundException {
                                                    if (intRef.element < arrayList.size()) {
                                                        List<String> list = arrayList.get(intRef.element);
                                                        String str = (String) CollectionsKt___CollectionsKt.firstOrNull((List) list);
                                                        String str2 = "";
                                                        if (str == null) {
                                                            str = "";
                                                        }
                                                        String str3 = (String) CollectionsKt___CollectionsKt.getOrNull(list, 1);
                                                        if (str3 != null) {
                                                            str2 = str3;
                                                        }
                                                        otherAnchor.LJJLIIIJILLIZJL(textView2, textView, str, str2);
                                                    }
                                                    Ref.IntRef intRef2 = intRef;
                                                    int i2 = intRef2.element + 1;
                                                    intRef2.element = i2;
                                                    if (i2 >= arrayList.size()) {
                                                        intRef.element = 0;
                                                    }
                                                    otherAnchor.V0.postDelayed(this, iOptInt * 1000);
                                                }
                                            }, iOptInt2 * 1000);
                                        }
                                    }
                                }
                                Intrinsics.checkNotNull(strOptString2);
                                otherAnchor.LJJLIIIJILLIZJL(textView2, textView, strOptString2, strOptString);
                            }
                        }
                    }
                }, Integer.valueOf(iIntValue * 1000), Boolean.FALSE);
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.base.ui.anchor.BaseAnimateAnchor
    public final void LJJIII() {
        String aid;
        String authorUid;
        AnchorInfo anchorInfo;
        String logExtra;
        AnchorInfo anchorInfo2;
        this.T = true;
        C1007470cDO c1007470cDO = new C1007470cDO();
        Aweme aweme = this.l;
        String id = null;
        if (aweme != null) {
            aid = aweme.getAid();
        } else {
            aid = null;
        }
        c1007470cDO.LJFF("group_id", aid);
        Aweme aweme2 = this.l;
        if (aweme2 != null) {
            authorUid = aweme2.getAuthorUid();
        } else {
            authorUid = null;
        }
        c1007470cDO.LJFF("author_id", authorUid);
        Aweme aweme3 = this.l;
        if (aweme3 != null && (anchorInfo2 = aweme3.getAnchorInfo()) != null) {
            id = anchorInfo2.getId();
        }
        c1007470cDO.LJFF("anchor_id", id);
        Aweme aweme4 = this.l;
        if (aweme4 != null && (anchorInfo = aweme4.getAnchorInfo()) != null && (logExtra = anchorInfo.getLogExtra()) != null) {
            JSONObject jSONObject = new JSONObject(logExtra);
            Iterator<String> itKeys = jSONObject.keys();
            Intrinsics.checkNotNullExpressionValue(itKeys, "keys(...)");
            while (itKeys.hasNext()) {
                String next = itKeys.next();
                c1007470cDO.LIZLLL(next, jSONObject.optString(next));
            }
        }
        IAppLogDepend iAppLogDepend = C1544500qBZ.LIZIZ;
        if (iAppLogDepend != null) {
            iAppLogDepend.onEventV3Map("anchor_entrance_title_change", c1007470cDO.LIZ);
        }
    }

    public final int LJJIZ() {
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        ViewGroup viewGroup;
        ViewGroup.MarginLayoutParams marginLayoutParams;
        int marginStart;
        int marginEnd;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.a, R.id.ann);
        int i = 0;
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 == null || (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.a, R.id.t5__res_0x7f0a8427)) == null || (viewGroup = this.j) == null) {
            return 0;
        }
        ViewGroup.LayoutParams layoutParams = viewGroup.getLayoutParams();
        if ((layoutParams instanceof ViewGroup.MarginLayoutParams) && (marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams) != null) {
            if (marginLayoutParams.getMarginStart() > 0) {
                marginStart = marginLayoutParams.getMarginStart();
            } else {
                marginStart = marginLayoutParams.leftMargin;
            }
            if (marginLayoutParams.getMarginEnd() > 0) {
                marginEnd = marginLayoutParams.getMarginEnd();
            } else {
                marginEnd = marginLayoutParams.rightMargin;
            }
            i = marginStart + marginEnd;
        }
        return ((viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2.getLayoutParams().width - viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.getPaddingLeft()) - viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.getPaddingRight()) - i;
    }

    public final void LJJJJL() {
        AnchorInfo anchorInfo;
        String extra;
        Aweme aweme;
        AnchorInfo anchorInfo2;
        String openUrl;
        AnchorInfo anchorInfo3;
        AnchorInfo anchorInfo4;
        Aweme aweme2 = this.l;
        if (aweme2 != null && (anchorInfo = aweme2.getAnchorInfo()) != null && (extra = anchorInfo.getExtra()) != null) {
            String logExtra = null;
            if (LJJLIIIJJIZ() && (aweme = this.l) != null && (anchorInfo2 = aweme.getAnchorInfo()) != null && (openUrl = anchorInfo2.getOpenUrl()) != null) {
                Uri.Builder builderBuildUpon = Uri.parse(openUrl).buildUpon();
                Aweme aweme3 = this.l;
                if (aweme3 != null && (anchorInfo4 = aweme3.getAnchorInfo()) != null) {
                    logExtra = anchorInfo4.getLogExtra();
                }
                Uri uriBuild = builderBuildUpon.appendQueryParameter("log_extra", logExtra).appendQueryParameter(MiPushMessage.KEY_EXTRA, extra).build();
                Aweme aweme4 = this.l;
                if (aweme4 != null && (anchorInfo3 = aweme4.getAnchorInfo()) != null) {
                    anchorInfo3.setOpenUrl(uriBuild.toString());
                }
            }
        }
    }

    public final void LJJLIIIJLLLLLLLZ() throws JSONException {
        Aweme aweme;
        AnchorInfo anchorInfo;
        Video video;
        int duration;
        int i;
        if (LJJIIJ() && this.V.length() != 0 && (aweme = this.l) != null && (anchorInfo = aweme.getAnchorInfo()) != null) {
            Integer type = anchorInfo.getType();
            int type2 = AnchorBusinessType.GAME_PROMOTE_ANCHOR.getTYPE();
            if (type != null && type.intValue() == type2) {
                if (this.W == 0) {
                    this.f8678X = true;
                    LJJL(this, "game_promote_anchor_entrance_full_show", null, null, 6);
                    setAnchorSubtitle(this.V, true, -4, 6, true);
                } else {
                    Aweme aweme2 = this.l;
                    if (aweme2 != null && (video = aweme2.getVideo()) != null && (duration = video.getDuration()) >= (i = this.W * 1000)) {
                        registerTask(duration, new Runnable() { // from class: X.19Ki
                            public CallbackRunnable _d_p;

                            @Override // java.lang.Runnable
                            public final void run() throws JSONException {
                                OtherAnchor otherAnchor = this.a;
                                otherAnchor.f8678X = true;
                                OtherAnchor.LJJL(otherAnchor, "game_promote_anchor_entrance_full_show", null, null, 6);
                                OtherAnchor otherAnchor2 = this.a;
                                otherAnchor2.setAnchorSubtitle(otherAnchor2.V, true, -4, 6, true);
                                this.a.U = true;
                            }
                        }, Integer.valueOf(i), Boolean.FALSE);
                    }
                }
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.base.ui.anchor.BaseFeedsAnchor, X.InterfaceC21598119Xs
    public final void onDestroyView() {
        Disposable disposable;
        QArchLiveData<Boolean> qArchLiveData;
        MutableLiveData<Boolean> mutableLiveData;
        QArchLiveData<C18DY> qArchLiveData2;
        super.onDestroyView();
        if (LJJJI(this.l)) {
            C1673550tXi c1673550tXi = this.K;
            if (c1673550tXi != null && (qArchLiveData2 = c1673550tXi.a) != null) {
                qArchLiveData2.removeObserver(this.g1);
            }
            C1673550tXi c1673550tXi2 = this.K;
            if (c1673550tXi2 != null && (mutableLiveData = c1673550tXi2.b) != null) {
                mutableLiveData.removeObserver(this.b1);
            }
            C1673550tXi c1673550tXi3 = this.K;
            if (c1673550tXi3 != null && (qArchLiveData = c1673550tXi3.c) != null) {
                qArchLiveData.removeObserver(this.p1);
            }
        }
        this.Z = null;
        LJJLIIIJ(false);
        Disposable disposable2 = this.y1;
        if (disposable2 != null && !disposable2.isDisposed() && (disposable = this.y1) != null) {
            disposable.dispose();
        }
    }

    @Override // com.ss.android.ugc.aweme.base.ui.anchor.BaseAnimateAnchor, com.ss.android.ugc.aweme.base.ui.anchor.BaseFeedsAnchor, X.InterfaceC21598119Xs
    public final void LJ() {
        AnchorInfo anchorInfo;
        Integer type;
        Aweme aweme = this.l;
        if (aweme != null && (anchorInfo = aweme.getAnchorInfo()) != null && (type = anchorInfo.getType()) != null) {
            if (ArraysKt___ArraysKt.contains(C1, type.intValue())) {
                type.intValue();
                LJJJJZ(this, "anchor_break", new C18DY("anchor", "feed_anchor_ad", null, 4), null, null, 12);
                LJJJLZIJ("anchor_break");
            }
        }
        this.S = 0L;
        this.H0 = 0L;
        C21563119Kg c21563119Kg = this.Z;
        if (c21563119Kg != null) {
            c21563119Kg.LIZ();
        }
        LJJJJLL();
        super.LJ();
        RemoteImageView remoteImageView = this.c;
        Intrinsics.checkNotNull(remoteImageView, "null cannot be cast to non-null type android.widget.ImageView");
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(remoteImageView, null);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.f, null);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.d, null);
        DmtTextView dmtTextView = this.h;
        if (dmtTextView != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(dmtTextView, null);
        }
        DmtTextView dmtTextView2 = this.i;
        if (dmtTextView2 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(dmtTextView2, null);
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.j, null);
        TextView textView = this.P;
        if (textView != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(textView, null);
        }
        TextView textView2 = this.Q;
        if (textView2 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(textView2, null);
        }
        setAnchorSubtitle("", false, 0, 0, false);
        LJJLIIIJ(false);
        QmiHandler.removeCallbacksAndMessages2(this.V0, null);
    }

    public final void LJJJJJ() throws JSONException {
        AnchorInfo anchorInfo;
        String openUrl;
        Uri uri;
        AnchorInfo anchorInfo2;
        Aweme aweme = this.l;
        if (aweme != null && (anchorInfo = aweme.getAnchorInfo()) != null && (openUrl = anchorInfo.getOpenUrl()) != null && (uri = Uri.parse(openUrl)) != null && uri.getQueryParameterNames().contains("cloud_game_info")) {
            Uri.Builder builderBuildUpon = uri.buildUpon();
            builderBuildUpon.clearQuery();
            Set<String> queryParameterNames = uri.getQueryParameterNames();
            Intrinsics.checkNotNullExpressionValue(queryParameterNames, "getQueryParameterNames(...)");
            for (String str : queryParameterNames) {
                if (Intrinsics.areEqual(str, "cloud_game_info")) {
                    String queryParameter = uri.getQueryParameter(str);
                    if (queryParameter == null) {
                        return;
                    }
                    JSONObject jSONObject = new JSONObject(queryParameter);
                    JSONObject jSONObject2 = new JSONObject(jSONObject.optString(MiPushMessage.KEY_EXTRA));
                    Intrinsics.checkNotNull(jSONObject2.optString("video_enter_from"));
                    if (!StringsKt__StringsKt.isBlank(r0)) {
                        return;
                    }
                    jSONObject2.put("video_enter_from", this.G);
                    jSONObject.put(MiPushMessage.KEY_EXTRA, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject2));
                    builderBuildUpon.appendQueryParameter("cloud_game_info", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject));
                } else {
                    builderBuildUpon.appendQueryParameter(str, uri.getQueryParameter(str));
                }
            }
            Aweme aweme2 = this.l;
            if (aweme2 != null && (anchorInfo2 = aweme2.getAnchorInfo()) != null) {
                anchorInfo2.setOpenUrl(builderBuildUpon.build().toString());
            }
        }
    }

    public final void LJJJJJL() throws JSONException {
        AnchorInfo anchorInfo;
        String mpUrl;
        JSONObject jSONObject;
        String requestId;
        String authorUid;
        AwemeRawAd awemeRawAdLIZIZ;
        String str;
        AnchorInfo anchorInfo2;
        AnchorInfo anchorInfo3;
        String id;
        Aweme aweme = this.l;
        if (aweme != null && (anchorInfo = aweme.getAnchorInfo()) != null && (mpUrl = anchorInfo.getMpUrl()) != null) {
            Uri uri = Uri.parse(mpUrl);
            String queryParameter = uri.getQueryParameter("bdp_log");
            if (queryParameter != null) {
                jSONObject = new JSONObject(queryParameter);
            } else {
                jSONObject = new JSONObject();
            }
            Aweme aweme2 = this.l;
            String str2 = "";
            if (aweme2 == null || (requestId = aweme2.getRequestId()) == null) {
                requestId = "";
            }
            jSONObject.put("impr_id", requestId);
            Aweme aweme3 = this.l;
            if (aweme3 == null || (authorUid = aweme3.getAuthorUid()) == null) {
                authorUid = "";
            }
            jSONObject.put("author_id", authorUid);
            Aweme aweme4 = this.l;
            if (aweme4 != null && (anchorInfo3 = aweme4.getAnchorInfo()) != null && (id = anchorInfo3.getId()) != null) {
                str2 = id;
            }
            jSONObject.put("anchor_id", str2);
            Aweme aweme5 = this.l;
            if (aweme5 != null) {
                awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(aweme5);
            } else {
                awemeRawAdLIZIZ = null;
            }
            if (C193I.LJI(awemeRawAdLIZIZ)) {
                str = "dou_plus";
            } else if (C193I.LJFF(this.l)) {
                str = "effective_ad";
            } else {
                str = "natural";
            }
            jSONObject.put("is_ad_channel", str);
            jSONObject.put("entrance_form", UGCMonitor.TYPE_VIDEO);
            jSONObject.put("enter_from_merge", this.G);
            jSONObject.put("enter_position", "in_video_tag");
            Aweme aweme6 = this.l;
            if (aweme6 != null && (anchorInfo2 = aweme6.getAnchorInfo()) != null) {
                Uri.Builder builderBuildUpon = uri.buildUpon();
                String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject);
                Intrinsics.checkNotNullExpressionValue(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, "toString(...)");
                anchorInfo2.setMpUrl(builderBuildUpon.appendQueryParameter("bdp_log", StringsKt__StringsJVMKt.replace$default(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, "\\/", "/", false, 4, (Object) null)).build().toString());
            }
        }
    }

    public final void LJJJJLL() {
        this.j.setVisibility(8);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.a, R.id.tsr);
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setVisibility(0);
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.a, R.id.t_v);
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 != null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2.setVisibility(0);
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.a, R.id.divider);
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 != null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3.setVisibility(0);
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.a, R.id.e_4_res_0x7f0a263d);
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 != null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4.setVisibility(0);
        }
        TextView textView = this.Q;
        if (textView != null) {
            textView.setTextSize(11.0f);
            textView.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(textView.getContext(), R.color.__res_0x7f060097));
            ViewGroup.LayoutParams layoutParams = textView.getLayoutParams();
            layoutParams.height = -2;
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(textView, layoutParams);
            textView.setEllipsize(TextUtils.TruncateAt.END);
            textView.setBackground(null);
            textView.setPadding(0, 0, 0, 0);
        }
        TextView textView2 = this.P;
        if (textView2 != null) {
            textView2.setTextSize(11.0f);
            ViewGroup.LayoutParams layoutParams2 = textView2.getLayoutParams();
            Intrinsics.checkNotNull(layoutParams2, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams2;
            int iLIZIZ = (int) C085A.LIZIZ(7);
            marginLayoutParams.setMarginEnd(iLIZIZ);
            marginLayoutParams.rightMargin = iLIZIZ;
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(textView2, marginLayoutParams);
            textView2.setEllipsize(TextUtils.TruncateAt.END);
            textView2.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(textView2.getContext(), R.color.__res_0x7f060097));
            textView2.setBackground(null);
            textView2.setPadding(0, 0, 0, 0);
        }
        ViewGroup.LayoutParams layoutParams3 = this.j.getLayoutParams();
        layoutParams3.height = (int) C085A.LIZJ(14);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(this.j, layoutParams3);
    }

    /* JADX WARN: Removed duplicated region for block: B:84:0x013a  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x0149  */
    @Override // com.ss.android.ugc.aweme.base.ui.anchor.BaseAnimateAnchor, com.ss.android.ugc.aweme.base.ui.anchor.BaseFeedsAnchor, X.InterfaceC21598119Xs
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZLLL() throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 333
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.base.ui.anchor.OtherAnchor.LIZLLL():void");
    }

    @Override // com.ss.android.ugc.aweme.base.ui.anchor.BaseFeedsAnchor
    public final void LJJ() throws JSONException {
        AnchorInfo anchorInfo;
        AnchorInfo anchorInfo2;
        final String id;
        final String extra;
        String str;
        String str2;
        AnchorInfo anchorInfo3;
        String openUrl;
        String host;
        IAppLogDepend iAppLogDepend;
        this.L0 = true;
        LJJL(this, "anchor_entrance_show", null, null, 6);
        LJJJJZ(this, "anchor_ad_entrance_show", null, null, null, 14);
        LJJJZ(this, "othershow", "page", true, false, 8);
        Aweme aweme = this.l;
        if (aweme != null && (anchorInfo3 = aweme.getAnchorInfo()) != null && (openUrl = anchorInfo3.getOpenUrl()) != null && (host = Uri.parse(openUrl).getHost()) != null && host.equals("webcast_live_appointment") && (iAppLogDepend = C1544500qBZ.LIZIZ) != null) {
            C1007470cDO c1007470cDO = new C1007470cDO();
            c1007470cDO.LJFF("enter_from_merge", this.G);
            c1007470cDO.LJFF("enter_method", "official_video_feed");
            iAppLogDepend.onEventV3Map("livesdk_live_program_entrance_show", c1007470cDO.LIZ);
        }
        LJJJLIIL("mp_show");
        if (this.P0) {
            LJJL(this, "anchor_entrance_real_show", null, null, 6);
        }
        Aweme aweme2 = this.l;
        if (aweme2 != null && (anchorInfo = aweme2.getAnchorInfo()) != null) {
            Integer type = anchorInfo.getType();
            int type2 = AnchorBusinessType.GAME_PROMOTE_ANCHOR.getTYPE();
            if (type != null && type.intValue() == type2 && (anchorInfo2 = aweme2.getAnchorInfo()) != null && anchorInfo2.getExtra() != null) {
                AnchorInfo anchorInfo4 = aweme2.getAnchorInfo();
                String str3 = "";
                if (anchorInfo4 == null || (id = anchorInfo4.getId()) == null) {
                    id = "";
                }
                AnchorInfo anchorInfo5 = aweme2.getAnchorInfo();
                if (anchorInfo5 == null || (extra = anchorInfo5.getExtra()) == null) {
                    extra = "{}";
                }
                Pair[] pairArr = new Pair[8];
                HashMap<String, String> map = this.I;
                if (map == null || (str = map.get("promote_game_name")) == null) {
                    str = "";
                }
                pairArr[0] = TuplesKt.to("game_name", str);
                pairArr[1] = TuplesKt.to("promote_game_id", id);
                pairArr[2] = TuplesKt.to("promote_scene", UGCMonitor.TYPE_VIDEO);
                String str4 = this.G;
                if (str4 == null) {
                    str4 = "";
                }
                pairArr[3] = TuplesKt.to("enter_from", str4);
                if (aweme2.isAd()) {
                    str2 = ProfileManager.VERSION;
                } else {
                    str2 = "0";
                }
                pairArr[4] = TuplesKt.to("is_ads", str2);
                String aid = aweme2.getAid();
                if (aid == null) {
                    aid = "";
                }
                pairArr[5] = TuplesKt.to("content_id", aid);
                String authorUid = aweme2.getAuthorUid();
                if (authorUid == null) {
                    authorUid = "";
                }
                pairArr[6] = TuplesKt.to("creator_id", authorUid);
                String requestId = aweme2.getRequestId();
                if (requestId != null) {
                    str3 = requestId;
                }
                pairArr[7] = TuplesKt.to("request_id", str3);
                final Map mapMapOf = MapsKt__MapsKt.mapOf(pairArr);
                AwemeAdRankUtilsKt.LIZJ(new Function0<Unit>() { // from class: com.ss.android.ugc.aweme.base.ui.anchor.OtherAnchor$trackRelatedGamesInstallStatus$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(0);
                    }

                    @Override // kotlin.jvm.functions.Function0
                    public /* bridge */ /* synthetic */ Unit invoke() {
                        IGameCPService gameCPService;
                        ArrayList arrayList = new ArrayList();
                        JSONArray jSONArray = new JSONArray(new JSONObject(extra).optString("simple_game_info_msg", "[]"));
                        if (jSONArray.length() > 0) {
                            int length = jSONArray.length();
                            int i = 0;
                            while (true) {
                                if (i >= length) {
                                    break;
                                }
                                JSONObject jSONObject = JSONArrayProtectorUtils.getJSONObject(jSONArray, i);
                                if (Intrinsics.areEqual(jSONObject.optString("game_id", ""), id)) {
                                    JSONArray jSONArrayOptJSONArray = new JSONObject(jSONObject.optString("game_attr", "{}")).optJSONArray("related_pkg_names");
                                    if (jSONArrayOptJSONArray != null) {
                                        int length2 = jSONArrayOptJSONArray.length();
                                        for (int i2 = 0; i2 < length2; i2++) {
                                            String strOptString = jSONArrayOptJSONArray.optString(i2, "");
                                            Intrinsics.checkNotNullExpressionValue(strOptString, "optString(...)");
                                            arrayList.add(strOptString);
                                        }
                                    }
                                } else {
                                    i++;
                                }
                            }
                        }
                        if (!arrayList.isEmpty() && (gameCPService = GameCPManager.getGameCPService()) != null) {
                            gameCPService.LLZZZIL(this.F, GameRelatePackageSource.VIDEO_ANCHOR, id, arrayList, mapMapOf);
                        }
                        return Unit.INSTANCE;
                    }
                });
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v32, types: [T, java.lang.Object, java.lang.String] */
    /* JADX WARN: Type inference failed for: r0v34, types: [T, java.lang.Object, java.lang.String] */
    public final void LJJIJIIJI() {
        AnchorInfo anchorInfo;
        String extra;
        int iIntValue;
        String id;
        String strOptString;
        AnchorInfo anchorInfo2;
        AnchorInfo anchorInfo3;
        try {
            Aweme aweme = this.l;
            if (aweme != null && (anchorInfo = aweme.getAnchorInfo()) != null && anchorInfo.getExtra() != null) {
                Aweme aweme2 = this.l;
                if (aweme2 == null || (anchorInfo3 = aweme2.getAnchorInfo()) == null || (extra = anchorInfo3.getExtra()) == null) {
                    extra = "{}";
                }
                JSONObject jSONObject = new JSONObject(extra);
                final String strOptString2 = jSONObject.optString("category_title");
                String strOptString3 = jSONObject.optString("sub_title");
                Intrinsics.checkNotNullExpressionValue(strOptString3, "optString(...)");
                this.V = strOptString3;
                String strOptString4 = jSONObject.optString("sub_title_change_time");
                Intrinsics.checkNotNullExpressionValue(strOptString4, "optString(...)");
                Integer intOrNull = StringsKt__StringNumberConversionsKt.toIntOrNull(strOptString4);
                if (intOrNull != null) {
                    iIntValue = intOrNull.intValue();
                } else {
                    iIntValue = 0;
                }
                this.W = iIntValue;
                final SparseArray sparseArray = new SparseArray();
                String strOptString5 = jSONObject.optString("real_time_title_list", "[]");
                Intrinsics.checkNotNull(strOptString5);
                if (strOptString5.length() > 0) {
                    JSONArray jSONArray = new JSONArray(strOptString5);
                    if (jSONArray.length() > 0) {
                        int length = jSONArray.length();
                        for (int i = 0; i < length; i++) {
                            JSONObject jSONObjectOptJSONObject = jSONArray.optJSONObject(i);
                            sparseArray.put(jSONObjectOptJSONObject.optInt("real_time_status"), jSONObjectOptJSONObject);
                        }
                    }
                }
                if (sparseArray.size() == 0) {
                    Intrinsics.checkNotNull(strOptString2);
                    LJJJJLI(strOptString2);
                }
                final Ref.ObjectRef objectRef = new Ref.ObjectRef();
                objectRef.element = "";
                final Ref.ObjectRef objectRef2 = new Ref.ObjectRef();
                objectRef2.element = "";
                Aweme aweme3 = this.l;
                if (aweme3 == null || (anchorInfo2 = aweme3.getAnchorInfo()) == null || (id = anchorInfo2.getId()) == null) {
                    id = "";
                }
                JSONArray jSONArray2 = new JSONArray(jSONObject.optString("simple_game_info_msg", "[]"));
                if (jSONArray2.length() <= 0) {
                    strOptString = "";
                } else {
                    int length2 = jSONArray2.length();
                    for (int i2 = 0; i2 < length2; i2++) {
                        JSONObject jSONObject2 = JSONArrayProtectorUtils.getJSONObject(jSONArray2, i2);
                        if (Intrinsics.areEqual(jSONObject2.optString("game_id", ""), id)) {
                            strOptString = jSONObject2.optString("game_attr", "{}");
                            Intrinsics.checkNotNullExpressionValue(strOptString, "optString(...)");
                            JSONObject jSONObject3 = new JSONObject(strOptString);
                            ?? OptString = jSONObject3.optString("android_package_name", "");
                            Intrinsics.checkNotNullExpressionValue(OptString, "optString(...)");
                            objectRef.element = OptString;
                            ?? OptString2 = jSONObject3.optString("android_package_version", "");
                            Intrinsics.checkNotNullExpressionValue(OptString2, "optString(...)");
                            objectRef2.element = OptString2;
                            break;
                        }
                    }
                    strOptString = "";
                }
                this.y1 = LJJIJIIJIL(this.F, id, (String) objectRef.element, strOptString, new Function5<String, Boolean, Boolean, Boolean, List<? extends PlatformSupportPkg>, Unit>() { // from class: com.ss.android.ugc.aweme.base.ui.anchor.OtherAnchor$bindGamePromoteRealTimeTitle$1$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(5);
                    }

                    /* JADX WARN: Removed duplicated region for block: B:66:0x0125  */
                    /* JADX WARN: Removed duplicated region for block: B:72:0x0136  */
                    /* JADX WARN: Removed duplicated region for block: B:74:0x0139  */
                    /* JADX WARN: Removed duplicated region for block: B:84:0x0167  */
                    /* JADX WARN: Removed duplicated region for block: B:90:0x018a  */
                    @Override // kotlin.jvm.functions.Function5
                    /*
                        Code decompiled incorrectly, please refer to instructions dump.
                        To view partially-correct add '--show-bad-code' argument
                    */
                    public /* bridge */ /* synthetic */ kotlin.Unit invoke(java.lang.String r10, java.lang.Boolean r11, java.lang.Boolean r12, java.lang.Boolean r13, java.util.List<? extends com.bytedance.android.gamecp.base.core.service.depend.PlatformSupportPkg> r14) throws org.json.JSONException {
                        /*
                            Method dump skipped, instructions count: 411
                            To view this dump add '--comments-level debug' option
                        */
                        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.base.ui.anchor.OtherAnchor$bindGamePromoteRealTimeTitle$1$1.invoke(java.lang.Object, java.lang.Object, java.lang.Object, java.lang.Object, java.lang.Object):java.lang.Object");
                    }
                });
                Result.m1866constructorimpl(Unit.INSTANCE);
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.ba.ui.an.ot", "bigapro6rea1titit", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
        }
    }

    @Override // com.ss.android.ugc.aweme.base.ui.anchor.BaseFeedsAnchor, X.InterfaceC21598119Xs
    public final void LJFF(String str) {
        C21563119Kg c21563119Kg = this.Z;
        if (c21563119Kg != null) {
            c21563119Kg.LIZ();
        }
    }

    @Override // com.ss.android.ugc.aweme.base.ui.anchor.BaseFeedsAnchor, X.InterfaceC21598119Xs
    public final void onClick(View view) {
        LJJIJL(view, null);
    }

    public final int LJJIL(Aweme aweme) {
        if (aweme != null && AwemeRawAdExtensions.LIZIZ(aweme) != null) {
            AwemeRawAd awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(aweme);
            Intrinsics.checkNotNull(awemeRawAdLIZIZ);
            if (awemeRawAdLIZIZ.getDouPlusType() != 2) {
                return 2;
            }
            return 1;
        }
        return 0;
    }

    public final boolean LJJJI(Aweme aweme) {
        IFeedPlayerCtrlService iFeedPlayerCtrlServiceLIZIZ;
        if (CommonAdDataBaseUtils.LJJIJIIJIL(aweme)) {
            if (this.v == QUIModuleBusinessScene.FEED_PLAYER_CTRL) {
                IFeedPlayerCtrlService.LIZ.getClass();
                Object serviceFromMap = MonsterSingleTon.getServiceFromMap(IFeedPlayerCtrlService.class, false);
                if (serviceFromMap != null) {
                    iFeedPlayerCtrlServiceLIZIZ = (IFeedPlayerCtrlService) serviceFromMap;
                } else {
                    iFeedPlayerCtrlServiceLIZIZ = FeedPlayerCtrlServiceImpl.LIZIZ();
                }
                Intrinsics.checkNotNullExpressionValue(iFeedPlayerCtrlServiceLIZIZ, "getService(...)");
                if (iFeedPlayerCtrlServiceLIZIZ.LIZ(aweme, this.G)) {
                    return true;
                }
            } else {
                return true;
            }
        }
        return false;
    }

    public final void LJJJJLI(String str) {
        if (LJJIIJ() && !TextUtils.isEmpty(str)) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append((char) 183);
            sb.append(str);
            addAnchorExtra(StringBuilderCache.release(sb), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#BFFFFFFF"));
        }
    }

    public final void LJJIJ(C1007470cDO c1007470cDO) {
        Intrinsics.checkNotNullParameter(c1007470cDO, "<this>");
        if (this.v == QUIModuleBusinessScene.COMMENT) {
            c1007470cDO.LIZLLL("show_from", "comment_panel");
        }
        if (this.v == QUIModuleBusinessScene.FEED_LAYER_MASK) {
            c1007470cDO.LIZLLL("show_from", "title_toast");
        }
        C16B6 c16b6 = this.o;
        if (c16b6 != null) {
            PhotosService.LIZIZ.LJJLIIIJJIZ(c16b6.LIZIZ, new OtherAnchor$appendAnchorParam$1$1(c1007470cDO));
        }
        Map<String, String> anchorEventData = C1027220cjF.LIZIZ().getAnchorEventData(this.l, this.G);
        if (anchorEventData != null) {
            for (String str : anchorEventData.keySet()) {
                c1007470cDO.LIZLLL(str, anchorEventData.get(str));
            }
        }
    }

    /* JADX WARN: Type inference failed for: r0v2, types: [T, kotlin.Unit] */
    public final void LJJLIIIJ(boolean z) {
        IGameCPService gameCPService;
        String aid;
        AnchorInfo anchorInfo;
        IGameCPService gameCPService2;
        if (z && LJJJJ()) {
            GameCPManager.LIZ.getClass();
            if (GameCPManager.LIZIZ && (gameCPService2 = GameCPManager.getGameCPService()) != null) {
                gameCPService2.preloadCloudGamePlugin();
            }
        }
        CallScope callScope = new CallScope();
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        if (!callScope.getHasMatched()) {
            CallResult callResult = callScope.getCallResult();
            if (LJJJJ()) {
                GameCPManager.LIZ.getClass();
                if (GameCPManager.LIZIZ && (gameCPService = GameCPManager.getGameCPService()) != null) {
                    Aweme aweme = this.l;
                    String id = null;
                    if (aweme != null) {
                        aid = aweme.getAid();
                    } else {
                        aid = null;
                    }
                    Aweme aweme2 = this.l;
                    if (aweme2 != null && (anchorInfo = aweme2.getAnchorInfo()) != null) {
                        id = anchorInfo.getId();
                    }
                    gameCPService.setVideoGamePromoteAnchorState(z, aid, id);
                }
            }
            callResult.value = Unit.INSTANCE;
        }
        callScope.getCallResult();
    }

    public static void LJJIJIL(Aweme aweme) {
        String str;
        String str2;
        Object obj;
        if (aweme != null && aweme.videoGameDataChannelConfig != null && (str = aweme.getvideoGameDataChannelConfigGameId()) != null && str.length() != 0 && (str2 = aweme.getvideoGameDataChannelConfigGumId()) != null && str2.length() != 0) {
            HashMap map = new HashMap();
            map.put("game_id", str);
            String str3 = "0";
            if (!aweme.isAd()) {
                obj = "0";
            } else {
                obj = ProfileManager.VERSION;
            }
            map.put("is_ads", obj);
            map.put("action_type", "promote_icon_click");
            map.put("host_id", String.valueOf(aweme.authorUserId));
            String aid = aweme.getAid();
            if (aid == null) {
                aid = "";
            }
            map.put("content_id", aid);
            map.put(Scene.SCENE_SERVICE, ProfileManager.VERSION);
            map.put("req_id", aweme.getRequestId());
            AnchorInfo anchorInfo = aweme.getAnchorInfo();
            if (anchorInfo != null) {
                Integer type = anchorInfo.getType();
                int type2 = AnchorBusinessType.GAME_PROMOTE_ANCHOR.getTYPE();
                if (type != null && type.intValue() == type2) {
                    str3 = ProfileManager.VERSION;
                }
            }
            map.put("if_promote_icon", str3);
            IGameCPService gameCPService = GameCPManager.getGameCPService();
            if (gameCPService != null) {
                gameCPService.LLLLLILLIL("douyin_game_content_consume_click_monitor", map);
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x004b  */
    /* JADX WARN: Removed duplicated region for block: B:37:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJJJJIZL(com.ss.android.ugc.aweme.feed.model.Aweme r8) {
        /*
            r7 = this;
            org.json.JSONArray r2 = new org.json.JSONArray
            r2.<init>()
            java.lang.String r5 = ""
            if (r8 == 0) goto L45
            com.ss.android.ugc.aweme.feed.model.AnchorInfo r0 = r8.getAnchorInfo()
            if (r0 == 0) goto L45
            java.lang.String r0 = r0.getExtra()
            if (r0 == 0) goto L45
            org.json.JSONObject r1 = new org.json.JSONObject     // Catch: java.lang.Throwable -> L2b
            r1.<init>(r0)     // Catch: java.lang.Throwable -> L2b
            org.json.JSONArray r6 = new org.json.JSONArray     // Catch: java.lang.Throwable -> L2b
            java.lang.String r0 = "simple_game_info_msg"
            java.lang.String r0 = r1.optString(r0, r5)     // Catch: java.lang.Throwable -> L2b
            r6.<init>(r0)     // Catch: java.lang.Throwable -> L2b
            kotlin.Unit r0 = kotlin.Unit.INSTANCE     // Catch: java.lang.Throwable -> L2e
            kotlin.Result.m1866constructorimpl(r0)     // Catch: java.lang.Throwable -> L2e
            goto L41
        L2b:
            r4 = move-exception
            r6 = r2
            goto L2f
        L2e:
            r4 = move-exception
        L2f:
            java.lang.String r3 = "c.s.a.u.aw.ba.ui.an.ot"
            java.lang.String r2 = "moancgai"
            java.lang.String r1 = "java/lang/Throwable"
            java.lang.String r0 = "1"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r3, r2, r1, r0)
            java.lang.Object r0 = kotlin.ResultKt.createFailure(r4)
            kotlin.Result.m1866constructorimpl(r0)
        L41:
            kotlin.Result.m1865boximpl(r0)
            r2 = r6
        L45:
            int r0 = r2.length()
            if (r0 > 0) goto L82
            X.0cDO r3 = new X.0cDO
            r3.<init>()
            if (r8 == 0) goto L5c
            java.lang.Long r0 = r8.authorUserId
            if (r0 == 0) goto L5c
            java.lang.String r1 = r0.toString()
            if (r1 != 0) goto L5d
        L5c:
            r1 = r5
        L5d:
            java.lang.String r0 = "promote_id"
            r3.LJFF(r0, r1)
            if (r8 == 0) goto L6b
            java.lang.String r0 = r8.getAid()
            if (r0 == 0) goto L6b
            r5 = r0
        L6b:
            java.lang.String r0 = "video_id"
            r3.LJFF(r0, r5)
            java.lang.String r1 = "is_comment"
            java.lang.String r0 = "0"
            r3.LJFF(r1, r0)
            com.bytedance.ies.android.base.runtime.depend.IAppLogDepend r2 = X.C1544500qBZ.LIZIZ
            if (r2 == 0) goto L82
            java.util.Map<java.lang.String, java.lang.String> r1 = r3.LIZ
            java.lang.String r0 = "dygame_anchor_data_null"
            r2.onEventV3Map(r0, r1)
        L82:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.base.ui.anchor.OtherAnchor.LJJJJIZL(com.ss.android.ugc.aweme.feed.model.Aweme):void");
    }

    public final void LJJJLIIL(String str) {
        String mpUrl;
        String strValueOf;
        String authorUid;
        String id;
        String aid;
        String str2;
        String requestId;
        AnchorInfo anchorInfo;
        AnchorInfo anchorInfo2;
        String mpUrl2;
        String queryParameter;
        AnchorInfo anchorInfo3;
        Aweme aweme = this.l;
        AwemeRawAd awemeRawAdLIZIZ = null;
        if (aweme != null && (anchorInfo3 = aweme.getAnchorInfo()) != null) {
            mpUrl = anchorInfo3.getMpUrl();
        } else {
            mpUrl = null;
        }
        if (!BdpApiUtils.isMicroAppSchema(mpUrl)) {
            return;
        }
        C1007470cDO c1007470cDO = new C1007470cDO();
        c1007470cDO.LJFF("enter_method", "click_label");
        Aweme aweme2 = this.l;
        String str3 = "";
        if (aweme2 == null || (anchorInfo2 = aweme2.getAnchorInfo()) == null || (mpUrl2 = anchorInfo2.getMpUrl()) == null) {
            strValueOf = "";
        } else {
            Uri uri = Uri.parse(mpUrl2);
            if (uri != null) {
                queryParameter = uri.getQueryParameter(Constants.APP_ID);
            } else {
                queryParameter = null;
            }
            strValueOf = String.valueOf(queryParameter);
        }
        c1007470cDO.LJFF("mp_id", strValueOf);
        Aweme aweme3 = this.l;
        if (aweme3 == null || (authorUid = aweme3.getAuthorUid()) == null) {
            authorUid = "";
        }
        c1007470cDO.LJFF("author_id", authorUid);
        Aweme aweme4 = this.l;
        if (aweme4 == null || (anchorInfo = aweme4.getAnchorInfo()) == null || (id = anchorInfo.getId()) == null) {
            id = "";
        }
        c1007470cDO.LJFF("anchor_id", id);
        Aweme aweme5 = this.l;
        if (aweme5 == null || (aid = aweme5.getAid()) == null) {
            aid = "";
        }
        c1007470cDO.LJFF("group_id", aid);
        Aweme aweme6 = this.l;
        if (aweme6 != null && (requestId = aweme6.getRequestId()) != null) {
            str3 = requestId;
        }
        c1007470cDO.LJFF("impr_id", str3);
        Aweme aweme7 = this.l;
        if (aweme7 != null) {
            awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(aweme7);
        }
        if (C193I.LJI(awemeRawAdLIZIZ)) {
            str2 = "dou_plus";
        } else if (C193I.LJFF(this.l)) {
            str2 = "effective_ad";
        } else {
            str2 = "natural";
        }
        c1007470cDO.LJFF("is_ad_channel", str2);
        c1007470cDO.LJFF("entrance_form", UGCMonitor.TYPE_VIDEO);
        c1007470cDO.LJFF("enter_from_merge", this.G);
        c1007470cDO.LJFF("enter_position", "in_video_tag");
        LJJIJ(c1007470cDO);
        AdAppendLogUtils.LJIIIIZZ().LIZIZ(this.l, c1007470cDO);
        IAppLogDepend iAppLogDepend = C1544500qBZ.LIZIZ;
        if (iAppLogDepend != null) {
            iAppLogDepend.onEventV3Map(str, c1007470cDO.LIZ);
        }
    }

    public final void LJJLIIIJLJLI(JSONObject jSONObject) throws JSONException {
        AnchorInfo anchorInfo;
        String strOptString = jSONObject.optString("category_title");
        String strOptString2 = jSONObject.optString("sub_title");
        String strOptString3 = jSONObject.optString("jump_schema");
        if (strOptString3 != null && strOptString3.length() != 0) {
            Aweme aweme = this.l;
            if (aweme != null && (anchorInfo = aweme.getAnchorInfo()) != null) {
                anchorInfo.setOpenUrl(strOptString3);
            }
            try {
                LJJJJJ();
            } catch (JSONException e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ba.ui.an.ot", "sgapro6rea1titit", "org/json/JSONException", ProfileManager.VERSION);
            }
            try {
                LJJJJL();
            } catch (Exception e2) {
                CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.ba.ui.an.ot", "sgapro6rea1titit", "java/lang/Exception", ProfileManager.VERSION);
            }
        }
        Intrinsics.checkNotNull(strOptString);
        LJJJJLI(strOptString);
        Intrinsics.checkNotNull(strOptString2);
        this.V = strOptString2;
        if (this.f8678X) {
            LJJLIIIJLLLLLLLZ();
        }
        HashMap<String, String> map = this.I;
        if (map != null) {
            map.put("anchor_promotegame_stage", jSONObject.optString("anchor_promotegame_stage"));
        }
        HashMap<String, String> map2 = this.I;
        if (map2 != null) {
            map2.put("first_sub_content", strOptString);
        }
        HashMap<String, String> map3 = this.I;
        if (map3 != null) {
            map3.put("more_text_content", this.V);
        }
        HashMap<String, String> map4 = this.I;
        if (map4 != null) {
            map4.put("more_text_type", jSONObject.optString("more_text_type"));
        }
        LJJJJZI();
    }

    public final void LJJLIIJ(C18DY c18dy) {
        AwemeRawAd awemeRawAdLIZIZ;
        Aweme aweme;
        Aweme aweme2;
        AwemeRawAd awemeRawAdLIZIZ2;
        AdEventData adEventData;
        AwemeRawAd awemeRawAdLIZIZ3;
        Aweme aweme3 = this.l;
        if (aweme3 != null && (awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(aweme3)) != null) {
            if (awemeRawAdLIZIZ.getStock_type() == 1 || (((aweme = this.l) != null && (awemeRawAdLIZIZ3 = AwemeRawAdExtensions.LIZIZ(aweme)) != null && awemeRawAdLIZIZ3.getAnchor_click_event_type() == 1) || ((aweme2 = this.l) != null && (awemeRawAdLIZIZ2 = AwemeRawAdExtensions.LIZIZ(aweme2)) != null && (adEventData = awemeRawAdLIZIZ2.getAdEventData()) != null && adEventData.getBlindAd() == 1))) {
                LJJJJZ(this, "click", c18dy, null, null, 12);
                ISendTrackService.LIZ.getClass();
                C930390aD4.LIZ().LIZ("click", awemeRawAdLIZIZ.getClickTrackUrlList(), awemeRawAdLIZIZ.getCreativeId(), awemeRawAdLIZIZ.getLogExtra());
            } else {
                if (!CommonAdDataBaseUtils.LJJJJ(this.l)) {
                    return;
                }
                LJJJJZ(this, "click", c18dy, "draw_ad", null, 8);
                ISendTrackService.LIZ.getClass();
                C930390aD4.LIZ().LIZ("click", awemeRawAdLIZIZ.getClickTrackUrlList(), awemeRawAdLIZIZ.getCreativeId(), awemeRawAdLIZIZ.getLogExtra());
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x003f  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0075  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJJJLZIJ(java.lang.String r11) {
        /*
            Method dump skipped, instructions count: 501
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.base.ui.anchor.OtherAnchor.LJJJLZIJ(java.lang.String):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x005f  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x006e  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0092  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x009f  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x00e7  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x012b  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x0135  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x0138  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x013b  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x013e  */
    @Override // com.ss.android.ugc.aweme.base.ui.anchor.BaseFeedsAnchor
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void mobAnchorClickRealImpl(java.lang.Integer r17) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 325
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.base.ui.anchor.OtherAnchor.mobAnchorClickRealImpl(java.lang.Integer):void");
    }

    public final void LJJIIJZLJL(C1007470cDO c1007470cDO, String str) {
        C0Y0O c0y0oF = C1IUN.LIZJ.F();
        Activity activity = this.F;
        ParamsBundle paramsBundle = new ParamsBundle();
        paramsBundle.put((Class<Class>) Aweme.class, (Class) this.l);
        Map<String, String> mapLIZIZ = c0y0oF.LIZIZ(activity, str, paramsBundle);
        if (mapLIZIZ != null) {
            for (Map.Entry<String, String> entry : mapLIZIZ.entrySet()) {
                c1007470cDO.LIZLLL(entry.getKey(), entry.getValue());
            }
        }
    }

    public final void LJJLI(C1007470cDO c1007470cDO, String str) {
        String strOptString;
        if (str == null) {
            return;
        }
        try {
            JSONObject jSONObject = new JSONObject(str);
            if (this.T) {
                c1007470cDO.LIZLLL("anchor_title", jSONObject.optString("animation_title"));
            }
            if (!this.T && !this.U) {
                strOptString = jSONObject.optString("default_title_type");
            } else {
                strOptString = jSONObject.optString("animation_title_type");
            }
            c1007470cDO.LJFF("anchor_type_list", strOptString);
            Result.m1866constructorimpl(c1007470cDO);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.ba.ui.an.ot", "seancanip", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:128:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:44:0x007c A[PHI: r14
      0x007c: PHI (r14v3 long) = (r14v1 long), (r14v4 long) binds: [B:42:0x0078, B:36:0x0067] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:46:0x007f  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0080  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x0092  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x0099 A[Catch: Exception -> 0x01b3, TRY_LEAVE, TryCatch #0 {Exception -> 0x01b3, blocks: (B:3:0x0006, B:5:0x000e, B:8:0x0017, B:11:0x001f, B:13:0x002b, B:14:0x002f, B:17:0x0037, B:19:0x003e, B:48:0x0082, B:49:0x008a, B:52:0x0093, B:54:0x0099, B:57:0x00a6, B:59:0x00ac, B:62:0x00b3, B:64:0x00bc, B:67:0x00c3, B:70:0x00cc, B:72:0x00d5, B:75:0x00dc, B:77:0x00e5, B:79:0x00eb, B:82:0x00f2, B:85:0x00fc, B:87:0x0108, B:90:0x010f, B:92:0x0116, B:95:0x011d, B:97:0x012a, B:98:0x012e, B:100:0x0174, B:105:0x017e, B:107:0x0187, B:109:0x018d, B:110:0x0191, B:112:0x0195, B:114:0x019b, B:115:0x019f, B:121:0x01ab, B:41:0x0074, B:38:0x006a, B:40:0x0070, B:20:0x0043), top: B:126:0x0006 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJJJJI(java.lang.String r19, java.lang.String r20) {
        /*
            Method dump skipped, instructions count: 446
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.base.ui.anchor.OtherAnchor.LJJJJI(java.lang.String, java.lang.String):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:104:0x01e3  */
    /* JADX WARN: Removed duplicated region for block: B:131:0x0238  */
    /* JADX WARN: Removed duplicated region for block: B:167:0x0120 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:176:? A[ADDED_TO_REGION, RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:50:0x00f5  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x0108  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x015b  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x017c A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:86:0x01a1  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x01a2  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x01ae A[Catch: all -> 0x01bc, TryCatch #4 {all -> 0x01bc, blocks: (B:80:0x017e, B:82:0x0184, B:84:0x018a, B:88:0x01a4, B:89:0x01a8, B:91:0x01ae, B:93:0x01b2, B:96:0x01b9), top: B:165:0x017e }] */
    @Override // com.ss.android.ugc.aweme.base.ui.anchor.BaseAnimateAnchor, com.ss.android.ugc.aweme.base.ui.anchor.BaseFeedsAnchor, X.InterfaceC21598119Xs
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJIILLIIL(org.json.JSONObject r21, com.ss.android.ugc.aweme.feed.model.Aweme r22) {
        /*
            Method dump skipped, instructions count: 759
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.base.ui.anchor.OtherAnchor.LJIILLIIL(org.json.JSONObject, com.ss.android.ugc.aweme.feed.model.Aweme):void");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:44:0x00aa  */
    /* JADX WARN: Type inference failed for: r0v88, types: [T, java.lang.String] */
    /* JADX WARN: Type inference failed for: r0v92, types: [T, java.lang.String] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJJIJL(android.view.View r22, X.C18DY r23) {
        /*
            Method dump skipped, instructions count: 716
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.base.ui.anchor.OtherAnchor.LJJIJL(android.view.View, X.18DY):void");
    }

    public final void LJJJIL(String str, String str2, Function3<? super String, ? super String, ? super String, Unit> function3) {
        String strOptString;
        JSONArray jSONArray;
        String str3 = "";
        String str4 = null;
        try {
            jSONArray = new JSONArray(new JSONObject(str).optString("simple_game_info_msg", ""));
        } catch (Throwable th) {
            th = th;
            strOptString = "";
        }
        if (jSONArray.length() <= 0) {
            return;
        }
        int length = jSONArray.length();
        String str5 = "";
        strOptString = "";
        for (int i = 0; i < length; i++) {
            try {
                JSONObject jSONObject = JSONArrayProtectorUtils.getJSONObject(jSONArray, i);
                JSONObject jSONObject2 = new JSONObject(jSONObject.optString("game_attr", "{}"));
                boolean zAreEqual = Intrinsics.areEqual(jSONObject2.optString("game_platform", ""), "2");
                if (Intrinsics.areEqual(jSONObject.optString("game_id", ""), str2)) {
                    String strOptString2 = jSONObject2.optString("open_schema", "");
                    if (zAreEqual) {
                        strOptString = jSONObject2.optString("game_name", "");
                        str5 = str2;
                        str4 = strOptString2;
                    }
                }
            } catch (Throwable th2) {
                th = th2;
                str3 = str5;
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.ba.ui.an.ot", "ifhamiga", "java/lang/Throwable", ProfileManager.VERSION);
                Result.m1866constructorimpl(ResultKt.createFailure(th));
                str5 = str3;
                if (str4 != null) {
                    return;
                }
            }
        }
        Result.m1866constructorimpl(Unit.INSTANCE);
        if (str4 != null && !StringsKt__StringsKt.isBlank(str4)) {
            function3.invoke(str5, strOptString, str4);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void LJJJLL(String str, String str2, String str3) {
        String authorUid;
        String id;
        String aid;
        AwemeRawAd awemeRawAdLIZIZ;
        String str4;
        String requestId;
        AnchorInfo anchorInfo;
        CallScope callScope = new CallScope();
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        callScope.getCallResult().value = "023037";
        callScope.setHasMatched(true);
        String str5 = "";
        if (!callScope.getHasMatched()) {
            callScope.getCallResult().value = "";
        }
        String str6 = (String) callScope.getCallResult().value;
        C1007470cDO c1007470cDO = new C1007470cDO();
        c1007470cDO.LJFF("enter_method", "click_label");
        c1007470cDO.LJFF("mp_id", str2);
        c1007470cDO.LJFF("mp_name", str3);
        Aweme aweme = this.l;
        if (aweme == null || (authorUid = aweme.getAuthorUid()) == null) {
            authorUid = "";
        }
        c1007470cDO.LJFF("author_id", authorUid);
        Aweme aweme2 = this.l;
        if (aweme2 == null || (anchorInfo = aweme2.getAnchorInfo()) == null || (id = anchorInfo.getId()) == null) {
            id = "";
        }
        c1007470cDO.LJFF("anchor_id", id);
        Aweme aweme3 = this.l;
        if (aweme3 == null || (aid = aweme3.getAid()) == null) {
            aid = "";
        }
        c1007470cDO.LJFF("group_id", aid);
        Aweme aweme4 = this.l;
        if (aweme4 != null && (requestId = aweme4.getRequestId()) != null) {
            str5 = requestId;
        }
        c1007470cDO.LJFF("impr_id", str5);
        Aweme aweme5 = this.l;
        if (aweme5 != null) {
            awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(aweme5);
        } else {
            awemeRawAdLIZIZ = null;
        }
        if (C193I.LJI(awemeRawAdLIZIZ)) {
            str4 = "dou_plus";
        } else if (C193I.LJFF(this.l)) {
            str4 = "effective_ad";
        } else {
            str4 = "natural";
        }
        c1007470cDO.LJFF("is_ad_channel", str4);
        c1007470cDO.LJFF("entrance_form", UGCMonitor.TYPE_VIDEO);
        c1007470cDO.LJFF("enter_from_merge", this.G);
        c1007470cDO.LJFF("launch_from", "live_play+");
        c1007470cDO.LJFF("location", "in_video_tag");
        c1007470cDO.LJFF("game_type", "live_play+");
        c1007470cDO.LJFF("position", "in_video_tag");
        c1007470cDO.LJFF("enter_from", "live_play+");
        c1007470cDO.LJFF(Scene.SCENE_SERVICE, str6);
        LJJIJ(c1007470cDO);
        AdAppendLogUtils.LJIIIIZZ().LIZIZ(this.l, c1007470cDO);
        IAppLogDepend iAppLogDepend = C1544500qBZ.LIZIZ;
        if (iAppLogDepend != null) {
            iAppLogDepend.onEventV3Map(str, c1007470cDO.LIZ);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:36:0x00a1  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJJLIIIIJ(X.C1007470cDO r15, java.lang.String r16, java.lang.String r17) {
        /*
            r14 = this;
            java.lang.String r4 = "1"
            java.lang.String r5 = ""
            r13 = 0
            r2 = r16
            if (r2 == 0) goto La8
            int r0 = r2.length()
            if (r0 == 0) goto La8
            r8 = r17
            if (r8 == 0) goto La8
            int r0 = r8.length()
            if (r0 == 0) goto La8
            org.json.JSONArray r0 = new org.json.JSONArray
            r0.<init>()
            org.json.JSONObject r1 = new org.json.JSONObject     // Catch: java.lang.Throwable -> L7e
            r1.<init>(r2)     // Catch: java.lang.Throwable -> L7e
            org.json.JSONArray r7 = new org.json.JSONArray     // Catch: java.lang.Throwable -> L7e
            java.lang.String r0 = "simple_game_info_msg"
            java.lang.String r0 = r1.optString(r0, r5)     // Catch: java.lang.Throwable -> L7e
            r7.<init>(r0)     // Catch: java.lang.Throwable -> L7e
            int r0 = r7.length()     // Catch: java.lang.Throwable -> L7e
            if (r0 > 0) goto L35
            return
        L35:
            int r3 = r7.length()     // Catch: java.lang.Throwable -> L7e
            r6 = r5
            r2 = 0
            r12 = 0
            r11 = 0
        L3d:
            if (r2 >= r3) goto L78
            org.json.JSONObject r9 = com.bytedance.mt.protector.impl.JSONArrayProtectorUtils.getJSONObject(r7, r2)     // Catch: java.lang.Throwable -> L82
            org.json.JSONObject r10 = new org.json.JSONObject     // Catch: java.lang.Throwable -> L82
            java.lang.String r1 = "game_attr"
            java.lang.String r0 = "{}"
            java.lang.String r0 = r9.optString(r1, r0)     // Catch: java.lang.Throwable -> L82
            r10.<init>(r0)     // Catch: java.lang.Throwable -> L82
            java.lang.String r0 = "game_platform"
            java.lang.String r1 = r10.optString(r0, r5)     // Catch: java.lang.Throwable -> L82
            java.lang.String r0 = "2"
            boolean r1 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)     // Catch: java.lang.Throwable -> L82
            java.lang.String r0 = "game_id"
            java.lang.String r0 = r9.optString(r0, r5)     // Catch: java.lang.Throwable -> L82
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r0, r8)     // Catch: java.lang.Throwable -> L82
            if (r0 == 0) goto L70
            if (r1 == 0) goto L6d
            java.lang.String r6 = "mini"
            goto L72
        L6d:
            java.lang.String r6 = "big"
            goto L76
        L70:
            if (r1 == 0) goto L76
        L72:
            r12 = 1
        L73:
            int r2 = r2 + 1
            goto L3d
        L76:
            r11 = 1
            goto L73
        L78:
            kotlin.Unit r0 = kotlin.Unit.INSTANCE     // Catch: java.lang.Throwable -> L82
            kotlin.Result.m1866constructorimpl(r0)     // Catch: java.lang.Throwable -> L82
            goto L95
        L7e:
            r3 = move-exception
            r12 = 0
            r11 = 0
            goto L84
        L82:
            r3 = move-exception
            r5 = r6
        L84:
            java.lang.String r2 = "java/lang/Throwable"
            java.lang.String r1 = "c.s.a.u.aw.ba.ui.an.ot"
            java.lang.String r0 = "segaip"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r3, r1, r0, r2, r4)
            java.lang.Object r0 = kotlin.ResultKt.createFailure(r3)
            kotlin.Result.m1866constructorimpl(r0)
            r6 = r5
        L95:
            if (r12 == 0) goto L9a
            if (r11 == 0) goto L9a
            r13 = 1
        L9a:
            java.lang.String r0 = "current_game_type"
            r15.LIZLLL(r0, r6)
            if (r13 != 0) goto La3
            java.lang.String r4 = "0"
        La3:
            java.lang.String r0 = "is_connected"
            r15.LIZLLL(r0, r4)
        La8:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.base.ui.anchor.OtherAnchor.LJJLIIIIJ(X.0cDO, java.lang.String, java.lang.String):void");
    }

    public static boolean LJJIIZ(float f, int i, int i2, TextView textView) {
        boolean z;
        ViewGroup.LayoutParams layoutParams = textView.getLayoutParams();
        Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type android.widget.LinearLayout.LayoutParams");
        LinearLayout.LayoutParams layoutParams2 = (LinearLayout.LayoutParams) layoutParams;
        layoutParams2.setMarginEnd(i2);
        layoutParams2.rightMargin = i2;
        int i3 = i - i2;
        if (f >= i3) {
            layoutParams2.width = i3;
            textView.setEllipsize(TextUtils.TruncateAt.END);
            z = false;
        } else {
            textView.setEllipsize(null);
            layoutParams2.width = -2;
            z = true;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(textView, layoutParams2);
        return z;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public OtherAnchor(ViewGroup parent, Activity activity, String str, C21562719Kc c21562719Kc) {
        super(parent);
        Intrinsics.checkNotNullParameter(parent, "parent");
        this.F = activity;
        this.G = str;
        this.H = c21562719Kc;
        this.V = "";
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "OtherAnchor_<init>_handler");
        this.V0 = transmitHandler;
        this.b1 = new AObjectS181S0100000_44(this, 67);
        this.g1 = new AObjectS95S0200000_44(this, parent, 5);
        this.p1 = new AObjectS181S0100000_44(this, 66);
        this.u1 = 1;
        this.v1 = 2;
        this.x1 = 3;
    }

    public final void LJJLIIIJILLIZJL(TextView textView, TextView textView2, String str, String str2) throws Resources.NotFoundException {
        ViewGroup.LayoutParams layoutParams = this.j.getLayoutParams();
        layoutParams.height = -2;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(this.j, layoutParams);
        Integer num = this.f8677O;
        if (num != null) {
            if (num.intValue() == 1) {
                textView.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(textView.getContext(), R.color.__res_0x7f060097));
                textView.setText(str);
                float fMeasureText = textView.getPaint().measureText(str);
                int iLIZIZ = (int) C085A.LIZIZ(4);
                int iLJJIZ = LJJIZ();
                if (LJJIIZ(fMeasureText, iLJJIZ, iLIZIZ, textView) && str2 != null && str2.length() != 0) {
                    textView.setBackground(null);
                    textView.setPadding(0, 0, 0, 0);
                    textView2.setVisibility(0);
                    textView2.setText(str2);
                    textView2.setTextSize(10.0f);
                    LJJIIZI(textView2, iLJJIZ, fMeasureText, iLIZIZ, textView2.getPaint().measureText(str2), C085A.LIZIZ(6), C085A.LIZIZ(5));
                    textView2.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(textView.getContext(), R.color.TextReverse));
                    textView2.setBackgroundResource(R.drawable.__res_0x7f080db5);
                    return;
                }
                textView.setBackgroundResource(R.drawable.__res_0x7f080db5);
                textView.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(textView.getContext(), R.color.TextReverse));
                textView2.setVisibility(8);
                return;
            }
            if (num.intValue() == 2) {
                LJJLIIIJJI(textView, textView2, str, str2, R.color.Secondary);
                return;
            }
            if (num.intValue() == 3) {
                textView.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(textView.getContext(), R.color.__res_0x7f060097));
                textView.setBackgroundResource(R.drawable.__res_0x7f080db5);
                textView.setText(str);
                float fMeasureText2 = textView.getPaint().measureText(str);
                int iLIZIZ2 = (int) C085A.LIZIZ(4);
                int iLJJIZ2 = LJJIZ();
                if (LJJIIZ(fMeasureText2, iLJJIZ2, iLIZIZ2, textView) && str2 != null && str2.length() != 0) {
                    textView.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(textView.getContext(), R.color.TextReverse));
                    textView2.setVisibility(0);
                    textView2.setText(str2);
                    LJJIIZI(textView2, iLJJIZ2, fMeasureText2, iLIZIZ2, textView2.getPaint().measureText(str2), C085A.LIZIZ(6), C085A.LIZIZ(5));
                    textView2.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(textView.getContext(), R.color.TextReverse));
                    textView2.setBackgroundResource(R.drawable.__res_0x7f080db5);
                    return;
                }
                textView.setBackgroundResource(R.drawable.__res_0x7f080db5);
                textView.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(textView.getContext(), R.color.TextReverse));
                textView2.setVisibility(8);
                return;
            }
        }
        LJJLIIIJJI(textView, textView2, str, str2, R.color.__res_0x7f062433);
    }

    public final Disposable LJJIJIIJIL(Context context, String str, String str2, String str3, Function5<? super String, ? super Boolean, ? super Boolean, ? super Boolean, ? super List<PlatformSupportPkg>, Unit> function5) {
        if (context == null) {
            Boolean bool = Boolean.FALSE;
            function5.invoke(str, bool, bool, bool, CollectionsKt__CollectionsKt.emptyList());
            return null;
        }
        Observable observableCreate = Observable.create(new AOSubscribeS87S1100000_22(context, str, 4));
        Intrinsics.checkNotNullExpressionValue(observableCreate, "create(...)");
        Observable observableCreate2 = Observable.create(new AOSubscribeS25S2100000_22(context, str2, str3, 1));
        Intrinsics.checkNotNullExpressionValue(observableCreate2, "create(...)");
        final AFLambdaS435S0000000_22 aFLambdaS435S0000000_22 = AFLambdaS435S0000000_22.get$arr$(84);
        Observable observableCombineLatest = Observable.combineLatest(observableCreate, observableCreate2, new BiFunction(aFLambdaS435S0000000_22) { // from class: X.0K43
            public final /* synthetic */ Function2 LIZ;

            {
                Intrinsics.checkNotNullParameter(aFLambdaS435S0000000_22, "function");
                this.LIZ = aFLambdaS435S0000000_22;
            }

            @Override // io.reactivex.functions.BiFunction
            public final /* synthetic */ Object apply(Object obj, Object obj2) {
                return this.LIZ.invoke(obj, obj2);
            }
        });
        C1637570sbg c1637570sbg = RxUtil.LIZ;
        return observableCombineLatest.compose(new C945080aal()).subscribe(new AConsumerS126S0100000_39((Function1) new ALambdaS134S1100000_8((Function5) function5, (Function5<? super String, ? super Boolean, ? super Boolean, ? super Boolean, ? super List<PlatformSupportPkg>, Unit>) str, (String) 0), 122), new AConsumerS126S0100000_39((Function1) new ALambdaS134S1100000_8((Function5) function5, (Function5<? super String, ? super Boolean, ? super Boolean, ? super Boolean, ? super List<PlatformSupportPkg>, Unit>) str, (String) 1), 122));
    }

    public final void LJJLIIIJJI(TextView textView, TextView textView2, String str, String str2, int i) throws Resources.NotFoundException {
        textView2.setVisibility(8);
        textView2.setBackground(null);
        textView2.setPadding(0, 0, 0, 0);
        if (str2 != null && str2.length() != 0) {
            str = textView.getResources().getString(R.string.__res_0x7f1187b1, str, str2);
            Intrinsics.checkNotNull(str);
        }
        int iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(textView.getContext(), i);
        textView.setText(str);
        textView.setTextColor(iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2);
        LJJIIZ(textView.getPaint().measureText(str), LJJIZ(), 0, textView);
        textView.setBackground(null);
        textView.setPadding(0, 0, 0, 0);
    }

    /* JADX WARN: Removed duplicated region for block: B:30:0x006b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LJJJZ(com.ss.android.ugc.aweme.base.ui.anchor.OtherAnchor r20, java.lang.String r21, java.lang.String r22, boolean r23, boolean r24, int r25) {
        /*
            Method dump skipped, instructions count: 359
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.base.ui.anchor.OtherAnchor.LJJJZ(com.ss.android.ugc.aweme.base.ui.anchor.OtherAnchor, java.lang.String, java.lang.String, boolean, boolean, int):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:185:0x02e0 A[PHI: r4
      0x02e0: PHI (r4v7 java.lang.String) = (r4v4 java.lang.String), (r4v4 java.lang.String), (r4v8 java.lang.String) binds: [B:45:0x009e, B:47:0x00a4, B:183:0x02dc] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:187:0x02e6  */
    /* JADX WARN: Removed duplicated region for block: B:188:0x02ea  */
    /* JADX WARN: Removed duplicated region for block: B:225:0x037e A[Catch: all -> 0x03f9, TryCatch #1 {all -> 0x03f9, blocks: (B:223:0x0378, B:225:0x037e, B:227:0x0384, B:230:0x038c, B:232:0x0397, B:234:0x039f, B:235:0x03a5, B:241:0x03b3, B:242:0x03b9, B:250:0x03c8, B:255:0x03dd, B:257:0x03e4, B:258:0x03ea, B:252:0x03d0, B:254:0x03d7), top: B:266:0x0378 }] */
    /* JADX WARN: Removed duplicated region for block: B:229:0x038a  */
    /* JADX WARN: Removed duplicated region for block: B:232:0x0397 A[Catch: all -> 0x03f9, TryCatch #1 {all -> 0x03f9, blocks: (B:223:0x0378, B:225:0x037e, B:227:0x0384, B:230:0x038c, B:232:0x0397, B:234:0x039f, B:235:0x03a5, B:241:0x03b3, B:242:0x03b9, B:250:0x03c8, B:255:0x03dd, B:257:0x03e4, B:258:0x03ea, B:252:0x03d0, B:254:0x03d7), top: B:266:0x0378 }] */
    /* JADX WARN: Removed duplicated region for block: B:236:0x03ab  */
    /* JADX WARN: Removed duplicated region for block: B:239:0x03b0  */
    /* JADX WARN: Removed duplicated region for block: B:240:0x03b1  */
    /* JADX WARN: Removed duplicated region for block: B:244:0x03c0  */
    /* JADX WARN: Removed duplicated region for block: B:245:0x03c1  */
    /* JADX WARN: Removed duplicated region for block: B:248:0x03c5  */
    /* JADX WARN: Removed duplicated region for block: B:257:0x03e4 A[Catch: all -> 0x03f9, TryCatch #1 {all -> 0x03f9, blocks: (B:223:0x0378, B:225:0x037e, B:227:0x0384, B:230:0x038c, B:232:0x0397, B:234:0x039f, B:235:0x03a5, B:241:0x03b3, B:242:0x03b9, B:250:0x03c8, B:255:0x03dd, B:257:0x03e4, B:258:0x03ea, B:252:0x03d0, B:254:0x03d7), top: B:266:0x0378 }] */
    /* JADX WARN: Removed duplicated region for block: B:30:0x0074  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LJJJJZ(com.ss.android.ugc.aweme.base.ui.anchor.OtherAnchor r26, java.lang.String r27, X.C18DY r28, java.lang.String r29, java.lang.Integer r30, int r31) {
        /*
            Method dump skipped, instructions count: 1035
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.base.ui.anchor.OtherAnchor.LJJJJZ(com.ss.android.ugc.aweme.base.ui.anchor.OtherAnchor, java.lang.String, X.18DY, java.lang.String, java.lang.Integer, int):void");
    }

    public static void LJJIIZI(TextView textView, int i, float f, int i2, float f2, float f3, float f4) {
        ViewGroup.LayoutParams layoutParams = textView.getLayoutParams();
        layoutParams.height = -2;
        float f5 = i2;
        float f6 = i;
        if (f + f5 + f2 + f3 + f4 >= f6) {
            layoutParams.width = (int) ((((f6 - f) - f5) - f4) - f3);
            textView.setEllipsize(TextUtils.TruncateAt.END);
        } else {
            textView.setEllipsize(null);
            layoutParams.width = -2;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(textView, layoutParams);
    }
}
