package com.ss.android.ugc.aweme.projectscreen_impl.service;

import X.AbstractC2264811De0;
import X.C094F;
import X.C1092160ePz;
import X.C1141200fh5;
import X.C20848816bT;
import X.C2264761Ddv;
import X.C2264801Ddz;
import X.C2264861De5;
import X.C2264881De7;
import X.C2264901De9;
import X.C2264931DeC;
import X.C395601Yx;
import X.C817760Vvn;
import X.C855730Xaq;
import X.InterfaceC1141180fh3;
import X.InterfaceC23545094i;
import X.RunnableC2264791Ddy;
import Y.ACListenerS59S0200000_48;
import Y.AObjectS525S0100000_48;
import android.app.Activity;
import android.content.Context;
import android.graphics.Typeface;
import android.text.TextUtils;
import android.util.LruCache;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.android.ug.ui.PendantAvoidService;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.dux.popover.DuxPopover;
import com.bytedance.dux.toast.DuxToast;
import com.bytedance.ott.sourceui.api.CastSourceUIManager;
import com.bytedance.ott.sourceui.api.common.interfaces.ICastSourceUIPlayerListener;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.Video;
import com.ss.android.ugc.aweme.feed.model.VideoControl;
import com.ss.android.ugc.aweme.feed.model.VideoUrlModel;
import com.ss.android.ugc.aweme.longervideo.landscape.cast.XiGuaLandscapeVideoCastSourceUIDependImpl;
import com.ss.android.ugc.aweme.projectscreen_api.api.ICastInnerService;
import com.ss.android.ugc.aweme.projectscreen_api.api.ICastService;
import com.ss.android.ugc.aweme.projectscreen_api.experiment.CastInnerEnableExperiment;
import com.ss.android.ugc.aweme.projectscreen_api.experiment.SVCastIconShowExperiment;
import com.ss.android.ugc.aweme.projectscreen_api.init.CastSettingsManager;
import com.ss.android.ugc.aweme.projectscreen_api.init.CastUIInitHelper;
import com.ss.android.ugc.aweme.projectscreen_impl.control.CastControlHelper;
import com.ss.android.ugc.aweme.projectscreen_impl.data.CastDataHelper;
import com.ss.android.ugc.aweme.projectscreen_impl.exp.CastSettingHelper;
import com.ss.android.ugc.aweme.projectscreen_impl.inner.data.CastInnerDataHelper;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import com.ss.android.ugc.aweme.utils.DateUtils;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.xiaomi.mipush.sdk.MiPushCommandMessage;
import java.lang.ref.WeakReference;
import java.util.List;
import kotlin.jvm.internal.ALambdaS932S0100000_48;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;
import t.TimonTransmit;

/* loaded from: classes44.dex */
public final class CastService implements ICastService {
    public static volatile CastService LJI;
    public boolean LIZIZ;
    public C1141200fh5 LIZJ;
    public boolean LIZLLL;
    public int LJ = -1;
    public final RunnableC2264791Ddy LJFF = new Runnable() { // from class: X.1Ddy
        public CallbackRunnable _d_p;

        @Override // java.lang.Runnable
        public final void run() {
            C2264881De7 c2264881De7 = C2264881De7.LIZ;
            C2264931DeC<Boolean> c2264931DeC = C2264881De7.LJIIIZ;
            if (c2264931DeC != null && Intrinsics.areEqual(c2264931DeC.getValue(), Boolean.TRUE) && c2264931DeC != null) {
                c2264931DeC.setValue(Boolean.FALSE);
            }
            this.a.LIZLLL = false;
        }
    };

    public static CastService LJIL() {
        if (LJI == null) {
            synchronized (CastService.class) {
                if (LJI == null) {
                    LJI = new CastService();
                }
            }
        }
        return LJI;
    }

    @Override // com.ss.android.ugc.aweme.projectscreen_api.api.ICastService
    public final void LJFF() {
    }

    @Override // com.ss.android.ugc.aweme.projectscreen_api.api.ICastService
    public final C094F getViewModel() {
        return C2264881De7.LIZ;
    }

    @Override // com.ss.android.ugc.aweme.projectscreen_api.api.ICastService
    public final int LJIJI() {
        LruCache<String, String> lruCache = CastSettingHelper.LIZ;
        return CastSettingsManager.LIZ().optInt("pre_load_index", 6);
    }

    @Override // com.ss.android.ugc.aweme.projectscreen_api.api.ICastService
    public final void init() {
        if (this.LIZIZ) {
            return;
        }
        CastControlHelper.a.LIZIZ();
        this.LIZIZ = true;
    }

    @Override // com.ss.android.ugc.aweme.projectscreen_api.api.ICastService
    public final void LIZJ() {
        if (C395601Yx.LIZ()) {
            CastUIInitHelper.INSTANCE.initCastUI();
            CastSourceUIManager.INSTANCE.preSearchDevice();
        }
    }

    @Override // com.ss.android.ugc.aweme.projectscreen_api.api.ICastService
    public final boolean LJIJ() {
        C2264901De9 value;
        C2264881De7 c2264881De7 = C2264881De7.LIZ;
        C2264931DeC<C2264901De9> c2264931DeC = C2264881De7.LJII;
        if (c2264931DeC != null && (value = c2264931DeC.getValue()) != null) {
            return CastSourceUIManager.INSTANCE.getShowControlFeedback(CastControlHelper.a.LIZ(value));
        }
        return false;
    }

    @Override // com.ss.android.ugc.aweme.projectscreen_api.api.ICastService
    public final void LIZ() {
        C2264881De7 c2264881De7 = C2264881De7.LIZ;
        C20848816bT<Boolean> c20848816bT = C2264881De7.LIZJ;
        if (c20848816bT == null || !Intrinsics.areEqual(c20848816bT.getValue(), Boolean.TRUE)) {
            CastSourceUIManager castSourceUIManager = CastSourceUIManager.INSTANCE;
            if (!castSourceUIManager.isCasting() && !Intrinsics.areEqual(C2264881De7.LIZLLL.getValue(), Boolean.TRUE)) {
                castSourceUIManager.stopPreSearchDevice();
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.projectscreen_api.api.ICastService
    public final void LIZIZ() {
        if (this.LIZLLL) {
            return;
        }
        C2264931DeC<Boolean> c2264931DeC = C2264881De7.LJIIIZ;
        if (c2264931DeC != null && Intrinsics.areEqual(c2264931DeC.getValue(), Boolean.FALSE)) {
            return;
        }
        C1141200fh5 c1141200fh5 = this.LIZJ;
        if (c1141200fh5 != null) {
            RunnableC2264791Ddy runnableC2264791Ddy = this.LJFF;
            LruCache<String, String> lruCache = CastSettingHelper.LIZ;
            TimonTransmit.android_view_View_postDelayed(c1141200fh5, runnableC2264791Ddy, CastSettingsManager.LIZ().optLong("cast_flow_item_delay_hide_duration", 180000L));
        }
        this.LIZLLL = true;
    }

    @Override // com.ss.android.ugc.aweme.projectscreen_api.api.ICastService
    public final boolean LJIIIIZZ(Aweme aweme) {
        return CastSettingHelper.LIZLLL(aweme);
    }

    @Override // com.ss.android.ugc.aweme.projectscreen_api.api.ICastService
    public final boolean LJIILLIIL(Aweme aweme) {
        return CastSettingHelper.LIZJ(aweme);
    }

    @Override // com.ss.android.ugc.aweme.projectscreen_api.api.ICastService
    public final void LJIIJJI(List<String> groupIdList) {
        Intrinsics.checkNotNullParameter(groupIdList, "groupIdList");
        CastSettingHelper.LIZ(groupIdList);
    }

    @Override // com.ss.android.ugc.aweme.projectscreen_api.api.ICastService
    public final void LJIJJ(C2264901De9 params) {
        Intrinsics.checkNotNullParameter(params, "params");
        CastSettingHelper.LIZIZ(params);
    }

    @Override // com.ss.android.ugc.aweme.projectscreen_api.api.ICastService
    public final void LJIIZILJ(C2264901De9 castParams) {
        Intrinsics.checkNotNullParameter(castParams, "castParams");
        CastSourceUIManager.INSTANCE.forceReplay(CastControlHelper.a.LIZ(castParams));
    }

    @Override // com.ss.android.ugc.aweme.projectscreen_api.api.ICastService
    public final View LJIILL(C2264901De9 params) {
        Context context;
        Intrinsics.checkNotNullParameter(params, "params");
        AbstractC2264811De0 abstractC2264811De0LIZ = CastControlHelper.a.LIZ(params);
        WeakReference<Context> weakReference = params.LIZJ;
        if (weakReference != null && (context = weakReference.get()) != null) {
            if (params.LJIIJ) {
                return CastSourceUIManager.INSTANCE.getCastLandscapeControlView(context, abstractC2264811De0LIZ);
            }
            return CastSourceUIManager.INSTANCE.getCastControlView(context, abstractC2264811De0LIZ);
        }
        return null;
    }

    @Override // com.ss.android.ugc.aweme.projectscreen_api.api.ICastService
    public final int LJI(Aweme aweme) {
        Video video;
        LruCache<String, String> lruCache = CastSettingHelper.LIZ;
        if (aweme == null || (video = aweme.getVideo()) == null) {
            return -1;
        }
        int duration = video.getDuration();
        int iOptInt = CastSettingsManager.LIZ().optInt("lpp_cast_icon_index", -1);
        if (iOptInt > -1) {
            return iOptInt;
        }
        if (duration <= 60000) {
            return CastSettingsManager.LIZ().optInt("lpp_cast_icon_index_less_than_one_minute", -1);
        }
        if (duration <= 300000) {
            return CastSettingsManager.LIZ().optInt("lpp_cast_icon_index_less_than_five_minutes", -1);
        }
        return CastSettingsManager.LIZ().optInt("lpp_cast_icon_index_more_than_five_minutes", -1);
    }

    @Override // com.ss.android.ugc.aweme.projectscreen_api.api.ICastService
    public final boolean LJIIL(String str) {
        String value;
        String value2;
        C2264901De9 value3;
        Aweme aweme;
        Aweme aweme2;
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        ICastInnerService.Companion companion = ICastInnerService.LIZ;
        String aid = null;
        if (companion.getInstance().LIZ()) {
            if (!companion.getInstance().LJII()) {
                return false;
            }
            C2264801Ddz c2264801Ddz = C2264801Ddz.LIZ;
            C2264901De9 value4 = C2264801Ddz.LIZLLL.getValue();
            if (value4 != null && (aweme2 = value4.LIZ) != null) {
                aid = aweme2.getAid();
            }
            return Intrinsics.areEqual(str, aid);
        }
        C2264881De7 c2264881De7 = C2264881De7.LIZ;
        C2264931DeC<String> c2264931DeC = C2264881De7.LJIIJ;
        if (c2264931DeC != null && c2264931DeC.getValue() != null) {
            C2264931DeC<String> c2264931DeC2 = C2264881De7.LJIIJJI;
            if (c2264931DeC2 != null) {
                value = c2264931DeC2.getValue();
            } else {
                value = null;
            }
            if (c2264931DeC != null) {
                value2 = c2264931DeC.getValue();
            } else {
                value2 = null;
            }
            if (Intrinsics.areEqual(value, value2)) {
                C2264931DeC<C2264901De9> c2264931DeC3 = C2264881De7.LJII;
                if (c2264931DeC3 != null && (value3 = c2264931DeC3.getValue()) != null && (aweme = value3.LIZ) != null) {
                    aid = aweme.getAid();
                }
                return Intrinsics.areEqual(str, aid);
            }
        }
        return false;
    }

    @Override // com.ss.android.ugc.aweme.projectscreen_api.api.ICastService
    public final void LJIILJJIL(C2264901De9 params) throws JSONException {
        Object originUri;
        Context context;
        String str;
        VideoControl videoControl;
        Video video;
        VideoUrlModel playAddr;
        Intrinsics.checkNotNullParameter(params, "params");
        CastInnerDataHelper castInnerDataHelper = CastInnerDataHelper.LIZ;
        CastInnerDataHelper.LJII = params.LJ;
        CastInnerDataHelper.LJIIIIZZ = params.LJI;
        if (CastInnerEnableExperiment.LIZ()) {
            ICastInnerService.LIZ.getInstance().LIZJ(params);
        }
        C2264881De7.LJJ.setValue(Integer.valueOf(params.LJIIL));
        C20848816bT<Boolean> c20848816bT = C2264881De7.LJIILLIIL;
        if (c20848816bT != null && Intrinsics.areEqual(c20848816bT.getValue(), Boolean.TRUE) && c20848816bT != null) {
            c20848816bT.setValue(Boolean.FALSE);
        }
        C2264761Ddv.LIZ = this.LJ;
        LruCache<String, String> lruCache = CastSettingHelper.LIZ;
        JSONObject jSONObject = new JSONObject();
        C2264761Ddv.LIZ(jSONObject, params);
        Aweme aweme = params.LIZ;
        String value = null;
        if (aweme != null && (video = aweme.getVideo()) != null && (playAddr = video.getPlayAddr()) != null) {
            originUri = playAddr.getOriginUri();
        } else {
            originUri = null;
        }
        jSONObject.put("video_id", originUri);
        jSONObject.put("is_cast", CastSettingHelper.LIZLLL(params.LIZ) ? 1 : 0);
        CastSourceUIManager castSourceUIManager = CastSourceUIManager.INSTANCE;
        castSourceUIManager.sendCastSDKLog("castsdk_mobile_screen_cast_click", jSONObject);
        if (!CastSettingHelper.LIZLLL(params.LIZ)) {
            Activity mainActivity = ActivityStack.getMainActivity();
            if (mainActivity != null) {
                Aweme aweme2 = params.LIZ;
                if (aweme2 == null || (videoControl = aweme2.getVideoControl()) == null || (str = videoControl.disableProjectScreenReason) == null) {
                    str = "当前内容暂不支持投屏";
                }
                DuxToast.showText(mainActivity, str);
            }
            JSONObject jSONObject2 = new JSONObject();
            C2264761Ddv.LIZ(jSONObject2, params);
            jSONObject2.put(MiPushCommandMessage.KEY_REASON, "disable");
            castSourceUIManager.sendCastSDKLog("castsdk_mobile_screen_cast_intercept", jSONObject2);
            return;
        }
        CastDataHelper.LIZ();
        C1141200fh5 c1141200fh5 = this.LIZJ;
        if (c1141200fh5 != null) {
            TimonTransmit.android_view_View_removeCallbacks(c1141200fh5, this.LJFF);
        }
        this.LIZLLL = false;
        C2264931DeC<Boolean> c2264931DeC = C2264881De7.LJIIIZ;
        if (c2264931DeC != null && Intrinsics.areEqual(c2264931DeC.getValue(), Boolean.TRUE) && c2264931DeC != null) {
            c2264931DeC.setValue(Boolean.FALSE);
        }
        if (castSourceUIManager.getCastingPlayInfo() != null) {
            ICastInnerService.Companion companion = ICastInnerService.LIZ;
            if (companion.getInstance().LIZ()) {
                if (companion.getInstance().LJII()) {
                    return;
                }
                C2264861De5 c2264861De5 = C2264861De5.a;
                ICastSourceUIPlayerListener iCastSourceUIPlayerListener = C2264861De5.b;
                castSourceUIManager.removeGlobalPlayListener(iCastSourceUIPlayerListener);
                castSourceUIManager.addGlobalPlayListener(iCastSourceUIPlayerListener);
                C2264801Ddz.LJ.setValue(Boolean.TRUE);
                return;
            }
            C2264931DeC<String> c2264931DeC2 = C2264881De7.LJIIJ;
            if (c2264931DeC2 != null) {
                C2264931DeC<String> c2264931DeC3 = C2264881De7.LJIIJJI;
                if (c2264931DeC3 != null) {
                    value = c2264931DeC3.getValue();
                }
                c2264931DeC2.setValue(value);
            }
            C2264881De7.LJII.setValue(params);
            return;
        }
        AbstractC2264811De0 abstractC2264811De0LIZ = CastControlHelper.a.LIZ(params);
        CastUIInitHelper.INSTANCE.initCastUI();
        castSourceUIManager.logScreenCastEnter(new ALambdaS932S0100000_48(abstractC2264811De0LIZ, 403));
        WeakReference<Context> weakReference = params.LIZJ;
        if (weakReference != null && (context = weakReference.get()) != null) {
            if (castSourceUIManager.startCast(context, abstractC2264811De0LIZ, params.LJIIJ) == 2) {
                C2264881De7.LIZLLL.setValue(Boolean.TRUE);
            } else {
                C2264881De7.LIZJ.setValue(Boolean.TRUE);
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:111:0x019f, code lost:
    
        if (kotlin.collections.ArraysKt___ArraysKt.contains(r4, r0) == false) goto L112;
     */
    @Override // com.ss.android.ugc.aweme.projectscreen_api.api.ICastService
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZLLL(X.C2264901De9 r10) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 811
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.projectscreen_impl.service.CastService.LIZLLL(X.1De9):void");
    }

    @Override // com.ss.android.ugc.aweme.projectscreen_api.api.ICastService
    public final void LJII(Aweme aweme, XiGuaLandscapeVideoCastSourceUIDependImpl.AnonymousClass1 callBack) {
        Intrinsics.checkNotNullParameter(callBack, "callBack");
        CastDataHelper.LIZLLL(aweme, 101, callBack);
    }

    @Override // com.ss.android.ugc.aweme.projectscreen_api.api.ICastService
    public final void LJIJJLI(JSONObject params, C2264901De9 castParams) throws JSONException {
        String originUri;
        Video video;
        VideoUrlModel playAddr;
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(castParams, "castParams");
        this.LJ = params.optInt("to_screen_bottom", -1);
        C2264761Ddv.LIZ(params, castParams);
        Aweme aweme = castParams.LIZ;
        if (aweme != null && (video = aweme.getVideo()) != null && (playAddr = video.getPlayAddr()) != null) {
            originUri = playAddr.getOriginUri();
        } else {
            originUri = null;
        }
        params.put("video_id", originUri);
        CastSourceUIManager.INSTANCE.sendCastSDKLog("castsdk_mobile_screen_cast_show", params);
    }

    @Override // com.ss.android.ugc.aweme.projectscreen_api.api.ICastService
    public final InterfaceC23545094i LJ(Context context, ViewGroup container) {
        ViewGroup viewGroup;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(container, "container");
        LruCache<String, String> lruCache = CastSettingHelper.LIZ;
        if (!CastSettingsManager.LIZ().optBoolean("is_show_flow_item", true)) {
            return null;
        }
        if (this.LIZJ == null) {
            Activity mainActivity = ActivityStack.getMainActivity();
            if (mainActivity != null) {
                C1141200fh5 c1141200fh5 = new C1141200fh5(mainActivity);
                this.LIZJ = c1141200fh5;
                c1141200fh5.setOnPositionChangedListener(new InterfaceC1141180fh3() { // from class: X.1Ddw
                    @Override // X.InterfaceC1141180fh3
                    public final void LIZ(View view) {
                        Intrinsics.checkNotNullParameter(view, "view");
                    }

                    @Override // X.InterfaceC1141180fh3
                    public final void LIZIZ() {
                        String aid;
                        String aid2;
                        String value;
                        C1141200fh5 c1141200fh52;
                        C2264901De9 value2;
                        Aweme aweme;
                        C2264901De9 value3;
                        Aweme aweme2;
                        C2264881De7 c2264881De7 = C2264881De7.LIZ;
                        C2264931DeC<C2264901De9> c2264931DeC = C2264881De7.LJII;
                        String value4 = null;
                        if (c2264931DeC != null && (value3 = c2264931DeC.getValue()) != null && (aweme2 = value3.LIZ) != null) {
                            aid = aweme2.getAid();
                        } else {
                            aid = null;
                        }
                        C2264931DeC<C2264901De9> c2264931DeC2 = C2264881De7.LJIIIIZZ;
                        if (c2264931DeC2 != null && (value2 = c2264931DeC2.getValue()) != null && (aweme = value2.LIZ) != null) {
                            aid2 = aweme.getAid();
                        } else {
                            aid2 = null;
                        }
                        if (Intrinsics.areEqual(aid, aid2)) {
                            C2264931DeC<String> c2264931DeC3 = C2264881De7.LJIIJ;
                            if (c2264931DeC3 != null) {
                                value = c2264931DeC3.getValue();
                            } else {
                                value = null;
                            }
                            C2264931DeC<String> c2264931DeC4 = C2264881De7.LJIIJJI;
                            if (c2264931DeC4 != null) {
                                value4 = c2264931DeC4.getValue();
                            }
                            if (Intrinsics.areEqual(value, value4) && (c1141200fh52 = this.LIZ.LIZJ) != null) {
                                c1141200fh52.LIZ();
                            }
                        }
                    }
                });
                PendantAvoidService pendantAvoidService = PendantAvoidService.LIZJ;
                AObjectS525S0100000_48 aObjectS525S0100000_48 = new AObjectS525S0100000_48(this, 9);
                pendantAvoidService.getClass();
                pendantAvoidService.LIZ.add(aObjectS525S0100000_48);
            }
            C1141200fh5 c1141200fh52 = this.LIZJ;
            if (c1141200fh52 != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(c1141200fh52, new ACListenerS59S0200000_48(this, context, 7));
            }
        }
        C1141200fh5 c1141200fh53 = this.LIZJ;
        if (c1141200fh53 != null) {
            ViewParent parent = c1141200fh53.getParent();
            if (!(parent instanceof ViewGroup)) {
                parent = null;
            }
            if (!Intrinsics.areEqual(parent, container)) {
                ViewParent parent2 = c1141200fh53.getParent();
                if ((parent2 instanceof ViewGroup) && (viewGroup = (ViewGroup) parent2) != null) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(viewGroup, c1141200fh53);
                }
                container.addView(c1141200fh53);
            }
        }
        return this.LIZJ;
    }

    @Override // com.ss.android.ugc.aweme.projectscreen_api.api.ICastService
    public final boolean LJIIIZ(Aweme aweme, String str, boolean z) {
        C2264931DeC<C2264901De9> c2264931DeC;
        C2264931DeC<Boolean> c2264931DeC2;
        C2264931DeC<Boolean> c2264931DeC3;
        if (aweme == null || !CastSourceUIManager.INSTANCE.hasSdkInit() || (c2264931DeC = C2264881De7.LJII) == null || c2264931DeC.getValue() == null) {
            return false;
        }
        LruCache<String, String> lruCache = CastSettingHelper.LIZ;
        if (!CastSettingsManager.LIZ().optBoolean("is_intercept_video_play", true)) {
            return false;
        }
        C2264931DeC<String> c2264931DeC4 = C2264881De7.LJIIJ;
        if (c2264931DeC4 != null) {
            if (c2264931DeC4.getValue() != null && (c2264931DeC3 = C2264881De7.LJIJ) != null && Intrinsics.areEqual(c2264931DeC3.getValue(), Boolean.TRUE)) {
                return true;
            }
            if (c2264931DeC4 != null && c2264931DeC4.getValue() != null && (c2264931DeC2 = C2264881De7.LJIILJJIL) != null && Intrinsics.areEqual(c2264931DeC2.getValue(), Boolean.TRUE)) {
                return true;
            }
        }
        if (LJIIL(aweme.getAid())) {
            return true;
        }
        if (z) {
            if (SVCastIconShowExperiment.LIZ()) {
                SVCastIconShowExperiment.LIZJ(str);
            }
            return false;
        }
        if (SVCastIconShowExperiment.LIZIZ()) {
            SVCastIconShowExperiment.LIZJ(str);
        }
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:49:0x0083  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x0096  */
    @Override // com.ss.android.ugc.aweme.projectscreen_api.api.ICastService
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean LJIIJ(com.ss.android.ugc.aweme.feed.model.Aweme r4, java.lang.String r5, boolean r6) {
        /*
            r3 = this;
            android.util.LruCache<java.lang.String, java.lang.String> r0 = com.ss.android.ugc.aweme.projectscreen_impl.exp.CastSettingHelper.LIZ
            boolean r0 = X.C1D7C.LIZIZ()
            r2 = 0
            if (r0 == 0) goto L23
            boolean r0 = com.ss.android.ugc.aweme.projectscreen_api.experiment.CastLegoShowIconExperiment.getDistance()
            if (r0 == 0) goto L23
            boolean r0 = X.C1D7C.LJ()
            r1 = 1
            if (r0 == 0) goto L24
            boolean r0 = com.ss.android.ugc.aweme.projectscreen_api.experiment.CastJXEnableExperiment.LIZ()
            if (r0 == 0) goto L24
            boolean r0 = com.ss.android.ugc.aweme.projectscreen_impl.exp.CastSettingHelper.LIZJ(r4)
            if (r0 == 0) goto L24
        L22:
            r2 = 1
        L23:
            return r2
        L24:
            boolean r0 = X.C1D7C.LJ()
            if (r0 == 0) goto L31
            boolean r0 = com.ss.android.ugc.aweme.projectscreen_api.experiment.CastJXEnableExperiment.LIZ()
            if (r0 != 0) goto L31
            return r2
        L31:
            boolean r0 = X.C1D7C.LJI()
            if (r0 == 0) goto L44
            boolean r0 = com.ss.android.ugc.aweme.projectscreen_api.experiment.CastHubbleEnableExperiment.LIZ()
            if (r0 == 0) goto L44
            boolean r0 = com.ss.android.ugc.aweme.projectscreen_impl.exp.CastSettingHelper.LIZJ(r4)
            if (r0 == 0) goto L44
            goto L22
        L44:
            boolean r0 = X.C1D7C.LJI()
            if (r0 == 0) goto L51
            boolean r0 = com.ss.android.ugc.aweme.projectscreen_api.experiment.CastHubbleEnableExperiment.LIZ()
            if (r0 != 0) goto L51
            return r2
        L51:
            java.lang.String r0 = "castLongVideo"
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r5, r0)
            if (r0 == 0) goto L68
            if (r4 == 0) goto L23
            boolean r0 = r4.isCopyRightLongVideo()
            if (r0 != r1) goto L23
            boolean r0 = X.C1D7C.LIZ()
            if (r0 != 0) goto L22
            return r2
        L68:
            if (r4 == 0) goto L96
            boolean r0 = r4.isCopyRightLongVideo()
            if (r0 != r1) goto L83
            java.lang.String r0 = "homepage_hot"
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r5, r0)
            if (r0 == 0) goto L81
            boolean r0 = X.C1D7C.LIZ()
            if (r0 != 0) goto L22
            if (r6 == 0) goto L23
            goto L22
        L81:
            if (r4 == 0) goto L96
        L83:
            boolean r0 = r4.isCopyRightLongVideo()
            if (r0 != r1) goto L96
            boolean r0 = X.C1D7C.LIZ()
            if (r0 == 0) goto L23
            boolean r0 = X.C1D7C.LIZ()
            if (r0 == 0) goto L23
            goto L22
        L96:
            if (r6 == 0) goto L9f
            boolean r0 = com.ss.android.ugc.aweme.projectscreen_api.experiment.SVCastIconShowExperiment.LIZ()
            if (r0 != 0) goto La6
            return r2
        L9f:
            boolean r0 = com.ss.android.ugc.aweme.projectscreen_api.experiment.SVCastIconShowExperiment.LIZIZ()
            if (r0 != 0) goto La6
            return r2
        La6:
            if (r5 != 0) goto Laa
            java.lang.String r5 = ""
        Laa:
            boolean r0 = com.ss.android.ugc.aweme.projectscreen_api.experiment.SVCastIconShowExperiment.LIZJ(r5)
            if (r0 == 0) goto L23
            boolean r0 = com.ss.android.ugc.aweme.projectscreen_impl.exp.CastSettingHelper.LIZJ(r4)
            if (r0 == 0) goto L23
            goto L22
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.projectscreen_impl.service.CastService.LJIIJ(com.ss.android.ugc.aweme.feed.model.Aweme, java.lang.String, boolean):boolean");
    }

    @Override // com.ss.android.ugc.aweme.projectscreen_api.api.ICastService
    public final void LJIILIIL(View view, FragmentActivity fragmentActivity, final C1092160ePz c1092160ePz) {
        if (view == null || fragmentActivity == null) {
            return;
        }
        C855730Xaq c855730Xaq = C855730Xaq.LIZJ;
        int i = 0;
        int iLIZ = c855730Xaq.LIZ(0, "key_cast_all_shown_popover_counts");
        LruCache<String, String> lruCache = CastSettingHelper.LIZ;
        if (iLIZ >= CastSettingsManager.LIZ().optInt("lpp_all_shown_popover_counts", 0) || c855730Xaq.LIZ(0, "key_cast_shown_popover_clicked") == 1) {
            return;
        }
        int iLIZ2 = c855730Xaq.LIZ(0, "key_cast_week_shown_popover_counts");
        if (iLIZ2 >= CastSettingsManager.LIZ().optInt("lpp_interval_shown_popover_counts", 0)) {
            if (DateUtils.LIZIZ(System.currentTimeMillis()) - c855730Xaq.LIZ(0, "key_cast_shown_popover_time") < 7) {
                return;
            } else {
                c855730Xaq.LIZLLL(DateUtils.LIZIZ(System.currentTimeMillis()), "key_cast_shown_popover_time");
            }
        } else {
            i = iLIZ2;
        }
        c855730Xaq.LIZLLL(i + 1, "key_cast_week_shown_popover_counts");
        c855730Xaq.LIZLLL(iLIZ + 1, "key_cast_all_shown_popover_counts");
        if (i == 0) {
            c855730Xaq.LIZLLL(DateUtils.LIZIZ(System.currentTimeMillis()), "key_cast_shown_popover_time");
        }
        DuxPopover.Builder builder = new DuxPopover.Builder(fragmentActivity);
        builder.setNeedArrow(true);
        String strOptString = CastSettingsManager.LIZ().optString("lpp_shown_popover_text", "投屏到TV观看，体验更佳");
        Intrinsics.checkNotNullExpressionValue(strOptString, "optString(...)");
        builder.setBubbleText(strOptString);
        builder.setAutoDismissDelayMillis(CastSettingsManager.LIZ().optLong("lpp_shown_popover_duration", 5000L));
        builder.setBgColor(C817760Vvn.LIZIZ(R.color.__res_0x7f0601d2));
        Typeface typefaceDefaultFromStyle = Typeface.defaultFromStyle(1);
        Intrinsics.checkNotNullExpressionValue(typefaceDefaultFromStyle, "defaultFromStyle(...)");
        builder.setTypeface(typefaceDefaultFromStyle);
        builder.setXOffset((int) UIUtils.dip2Px(fragmentActivity, 6.0f));
        builder.setOnClickListener(new DuxPopover.OnBubbleClickListener() { // from class: X.1Ddx
            @Override // com.bytedance.dux.popover.DuxPopover.OnBubbleClickListener
            public final void clickBubble() throws JSONException {
                C2264901De9 value;
                C855730Xaq.LIZJ.LIZLLL(1, "key_cast_shown_popover_clicked");
                InterfaceC1092170eQ0 interfaceC1092170eQ0 = c1092160ePz;
                if (interfaceC1092170eQ0 != null) {
                    interfaceC1092170eQ0.onClick();
                }
                C2264881De7 c2264881De7 = C2264881De7.LIZ;
                C2264931DeC<C2264901De9> c2264931DeC = C2264881De7.LJIIIIZZ;
                if (c2264931DeC != null && (value = c2264931DeC.getValue()) != null) {
                    this.LJIILJJIL(value);
                }
            }
        });
        builder.build().show(view, 8388613, true);
    }
}
