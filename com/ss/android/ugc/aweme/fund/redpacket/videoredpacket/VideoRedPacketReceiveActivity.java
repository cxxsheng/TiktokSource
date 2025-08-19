package com.ss.android.ugc.aweme.fund.redpacket.videoredpacket;

import X.AbstractC2184481AUp;
import X.C0MRZ;
import X.C1261510ip8;
import X.C1261570ipE;
import X.C1AYZ;
import X.C2184441AUl;
import X.C2184541AUv;
import X.C2185381AYb;
import X.C2185401AYd;
import X.C2185421AYf;
import android.os.Bundle;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.FixSpecialEffectControllerSetting;
import androidx.fragment.app.IgnoreAttachWindowSpecialEffectController;
import com.GlobalProxyLancet;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.sysoptimizer.EnterTransitionCrashOptimizer;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.fund.redpacket.RedPacketReceiveActivity;
import com.ss.android.ugc.aweme.fund.redpacket.def.RedPacketOpenStatus;
import com.ss.android.ugc.aweme.fund.redpacket.def.VideoRedPacketStatus;
import com.ss.android.ugc.aweme.fund.redpacket.model.RedPacketDetailResponse;
import com.ss.android.ugc.aweme.fund.redpacket.model.RedPacketInfo;
import com.ss.android.ugc.aweme.fund.redpacket.model.RedPacketInfoResponse;
import com.ss.android.ugc.aweme.fund.redpacket.model.RedPacketOpenResponse;
import com.ss.android.ugc.aweme.fund.redpacket.model.RedPacketReceiveConditionCheckInfo;
import com.ss.android.ugc.aweme.fund.redpacket.panel.RedPacketDetailPanel;
import com.ss.android.ugc.aweme.fund.redpacket.panel.RedPacketNormalOpenPanel;
import com.ss.android.ugc.aweme.fund.redpacket.panel.RedPacketOverDuePanel;
import com.ss.android.ugc.aweme.fund.redpacket.viewmodel.RedPacketDetailViewModel;
import com.ss.android.ugc.aweme.fund.redpacket.viewmodel.RedPacketOpenViewModel;
import com.ss.android.ugc.aweme.fund.redpacket.viewmodel.RedPacketOverDueViewModel;
import com.ss.android.ugc.aweme.lancet.jarvis.UserActionLancet;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS859S0100000_28;
import kotlin.jvm.internal.ALambdaS877S0100000_46;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes42.dex */
public final class VideoRedPacketReceiveActivity extends RedPacketReceiveActivity {
    public static final /* synthetic */ int v = 0;
    public Map<Integer, View> o = new LinkedHashMap();
    public final Lazy p = LazyKt__LazyJVMKt.lazy(new ALambdaS859S0100000_28(this, 269));
    public final Lazy q = LazyKt__LazyJVMKt.lazy(new ALambdaS859S0100000_28(this, 267));
    public final Lazy r = LazyKt__LazyJVMKt.lazy(new ALambdaS859S0100000_28(this, 270));
    public String s = "";

    /* renamed from: t, reason: collision with root package name */
    public final Lazy f10304t = LazyKt__LazyJVMKt.lazy(new ALambdaS877S0100000_46(this, 675));
    public final Lazy u = LazyKt__LazyJVMKt.lazy(new ALambdaS859S0100000_28(this, 268));

    @Override // com.ss.android.ugc.aweme.fund.redpacket.RedPacketReceiveActivity
    public final RedPacketDetailViewModel Y3() {
        return (RedPacketDetailViewModel) this.q.getValue();
    }

    @Override // com.ss.android.ugc.aweme.fund.redpacket.RedPacketReceiveActivity
    public final RedPacketOpenViewModel Z3() {
        return (RedPacketOpenViewModel) this.p.getValue();
    }

    @Override // com.ss.android.ugc.aweme.fund.redpacket.RedPacketReceiveActivity
    public final RedPacketOverDueViewModel a4() {
        return (RedPacketOverDueViewModel) this.r.getValue();
    }

    @Override // com.ss.android.ugc.aweme.fund.redpacket.RedPacketReceiveActivity, com.ss.android.ugc.aweme.im.sdk.chat.BaseImSlideActivity, com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onResume() {
        BtmSDK.INSTANCE.getService().getActivityLifeCycleAopListener().onActivityPreResumeAop(this);
        super.onResume();
    }

    @Override // com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onStart() {
        BtmSDK.INSTANCE.getService().getActivityLifeCycleAopListener().onActivityPreStartAop(this);
        super.onStart();
    }

    @Override // com.ss.android.ugc.aweme.fund.redpacket.RedPacketReceiveActivity, com.ss.android.ugc.aweme.im.sdk.chat.BaseImSlideActivity, com.ss.android.ugc.aweme.im.sdk.chat.BackPressOwnerActivity, com.ss.android.ugc.aweme.im.activity.BaseImAmeSSActivity, com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onStop() {
        super.onStop();
        if (EnterTransitionCrashOptimizer.getContext() != null) {
            try {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.fun.red.vid227.VideoRedPacketReceiveActivity", "com_ss_android_ugc_aweme_fund_redpacket_videoredpacket_VideoRedPacketReceiveActivity_com_bytedance_sysoptimizer_EnterTransitionLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
            }
        }
        try {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
        } catch (Throwable th2) {
            CatcherTrace.reportThrowable(th2, "c.s.a.u.aw.fun.red.vid227.VideoRedPacketReceiveActivity", "com_ss_android_ugc_aweme_fund_redpacket_videoredpacket_VideoRedPacketReceiveActivity_com_ss_android_ugc_aweme_lancet_ActivityEnterTransitionCoordinatorLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }

    @Override // com.ss.android.ugc.aweme.fund.redpacket.RedPacketReceiveActivity
    public final View _$_findCachedViewById(int i) {
        if (this.o == null) {
            this.o = new LinkedHashMap();
        }
        View viewFindViewById = this.o.get(Integer.valueOf(i));
        if (viewFindViewById == null) {
            viewFindViewById = findViewById(i);
            if (viewFindViewById != null) {
                this.o.put(Integer.valueOf(i), viewFindViewById);
            } else {
                return null;
            }
        }
        return viewFindViewById;
    }

    @Override // com.ss.android.ugc.aweme.fund.redpacket.RedPacketReceiveActivity, com.ss.android.ugc.aweme.im.sdk.chat.BaseImSlideActivity, com.ss.android.ugc.aweme.im.activity.BaseImAmeSSActivity, com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onCreate(Bundle bundle) {
        String str;
        C2185421AYf c2185421AYf;
        String name = VideoRedPacketReceiveActivity.class.getName();
        List<String> activityList = FixSpecialEffectControllerSetting.INSTANCE.getActivityList();
        if (activityList != null && !activityList.isEmpty() && activityList.contains(name)) {
            IgnoreAttachWindowSpecialEffectController.setController(getSupportFragmentManager());
        }
        C2185381AYb c2185381AYb = RedPacketReceiveActivity.n;
        if (!(c2185381AYb instanceof C2185421AYf) || (c2185421AYf = (C2185421AYf) c2185381AYb) == null || (str = c2185421AYf.LJI) == null) {
            str = "";
        }
        this.s = str;
        super.onCreate(bundle);
    }

    @Override // com.ss.android.ugc.aweme.fund.redpacket.RedPacketReceiveActivity
    public final RedPacketReceiveActivity.PanelType j4(C2185381AYb c2185381AYb) {
        RedPacketInfoResponse redPacketInfoResponse;
        RedPacketInfo redPacketInfoLJJLIIIJLLLLLLLZ;
        RedPacketReceiveConditionCheckInfo conditionCheckInfo;
        if (c2185381AYb == null) {
            C0MRZ.LIZIZ("VideoRedPacketReceiveActivity", "parsePanelType params null");
            return RedPacketReceiveActivity.PanelType.UNINITIALIZED;
        }
        if ((c2185381AYb instanceof C2185421AYf) && (redPacketInfoResponse = c2185381AYb.LIZJ) != null && (redPacketInfoLJJLIIIJLLLLLLLZ = redPacketInfoResponse.LJJLIIIJLLLLLLLZ()) != null && (conditionCheckInfo = redPacketInfoLJJLIIIJLLLLLLLZ.getConditionCheckInfo()) != null && Intrinsics.areEqual(conditionCheckInfo.getCanReceive(), Boolean.FALSE)) {
            return RedPacketReceiveActivity.PanelType.OVER_DUE;
        }
        RedPacketInfoResponse redPacketInfoResponse2 = c2185381AYb.LIZJ;
        RedPacketDetailResponse redPacketDetailResponse = c2185381AYb.LJ;
        if (redPacketInfoResponse2 != null && redPacketInfoResponse2.isValid()) {
            RedPacketInfo redPacketInfoLJJLIIIJLLLLLLLZ2 = redPacketInfoResponse2.LJJLIIIJLLLLLLLZ();
            Intrinsics.checkNotNull(redPacketInfoLJJLIIIJLLLLLLLZ2);
            if (redPacketInfoLJJLIIIJLLLLLLLZ2.isOverDueOrReceived()) {
                return RedPacketReceiveActivity.PanelType.OVER_DUE;
            }
            return RedPacketReceiveActivity.PanelType.OPEN;
        }
        if (redPacketDetailResponse != null && redPacketDetailResponse.isValid()) {
            return RedPacketReceiveActivity.PanelType.DETAIL;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("parsePanelType params invalid: ");
        sb.append(c2185381AYb);
        C0MRZ.LIZIZ("VideoRedPacketReceiveActivity", StringBuilderCache.release(sb));
        return RedPacketReceiveActivity.PanelType.UNINITIALIZED;
    }

    @Override // com.ss.android.ugc.aweme.fund.redpacket.RedPacketReceiveActivity
    public final void h4(RedPacketReceiveActivity.PanelType panelType) {
        RedPacketInfoResponse redPacketInfoResponse;
        RedPacketInfo redPacketInfoLJJLIIIJLLLLLLLZ;
        VideoRedPacketStatus videoRedPacketStatus;
        Intrinsics.checkNotNullParameter(panelType, "panelType");
        AbstractC2184481AUp abstractC2184481AUp = this.f;
        if (abstractC2184481AUp != null) {
            abstractC2184481AUp.LJIIIIZZ();
        }
        C2185381AYb c2185381AYb = RedPacketReceiveActivity.n;
        RedPacketInfoResponse redPacketInfoResponse2 = null;
        abstractC2184481AUp = null;
        AbstractC2184481AUp abstractC2184481AUp2 = null;
        if (c2185381AYb != null && c2185381AYb.LIZJ != null) {
            int i = C1AYZ.LIZ[panelType.ordinal()];
            if (i != 1) {
                if (i != 2) {
                    if (i != 3) {
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("panelType invalid: ");
                        sb.append(RedPacketReceiveActivity.n);
                        C0MRZ.LIZIZ("VideoRedPacketReceiveActivity", StringBuilderCache.release(sb));
                        finish();
                    } else {
                        RedPacketOverDuePanel redPacketOverDuePanel = new RedPacketOverDuePanel(this, (ViewGroup) _$_findCachedViewById(R.id.e1j), this);
                        if (_$_findCachedViewById(R.id.e1j) == null) {
                            StringBuilder sb2 = StringBuilderCache.get();
                            sb2.append("open fail: ");
                            sb2.append(RedPacketReceiveActivity.n);
                            C0MRZ.LIZIZ("VideoRedPacketReceiveActivity", StringBuilderCache.release(sb2));
                            finish();
                            abstractC2184481AUp2 = redPacketOverDuePanel;
                        } else {
                            StringBuilder sb3 = StringBuilderCache.get();
                            sb3.append("OverDue，orderNum : ");
                            C2185381AYb c2185381AYb2 = RedPacketReceiveActivity.n;
                            Intrinsics.checkNotNull(c2185381AYb2);
                            sb3.append(c2185381AYb2.LIZIZ);
                            C0MRZ.LIZJ("VideoRedPacketReceiveActivity", StringBuilderCache.release(sb3));
                            X3(new ALambdaS877S0100000_46(redPacketOverDuePanel, 677));
                            abstractC2184481AUp2 = redPacketOverDuePanel;
                        }
                    }
                } else {
                    C2185381AYb c2185381AYb3 = RedPacketReceiveActivity.n;
                    Intrinsics.checkNotNull(c2185381AYb3);
                    if (c2185381AYb3.LJ != null && _$_findCachedViewById(R.id.ezg) != null) {
                        AbstractC2184481AUp redPacketDetailPanel = new RedPacketDetailPanel(this, (ViewGroup) _$_findCachedViewById(R.id.ezg), this);
                        C2185381AYb c2185381AYb4 = RedPacketReceiveActivity.n;
                        Intrinsics.checkNotNull(c2185381AYb4);
                        redPacketDetailPanel.LJIIL(c2185381AYb4);
                        overridePendingTransition(R.anim.__res_0x7f0101b7, 0);
                        abstractC2184481AUp2 = redPacketDetailPanel;
                    } else {
                        C0MRZ.LIZIZ("VideoRedPacketReceiveActivity", "detailResponse is null");
                        finish();
                    }
                }
            } else {
                RedPacketNormalOpenPanel redPacketNormalOpenPanel = new RedPacketNormalOpenPanel(this, (ViewGroup) _$_findCachedViewById(R.id.e1g), this);
                StringBuilder sb4 = StringBuilderCache.get();
                sb4.append("orderNum : ");
                C2185381AYb c2185381AYb5 = RedPacketReceiveActivity.n;
                Intrinsics.checkNotNull(c2185381AYb5);
                sb4.append(c2185381AYb5.LIZIZ);
                C0MRZ.LIZJ("VideoRedPacketReceiveActivity", StringBuilderCache.release(sb4));
                if (_$_findCachedViewById(R.id.e1g) == null) {
                    StringBuilder sb5 = StringBuilderCache.get();
                    sb5.append("open fail: ");
                    sb5.append(RedPacketReceiveActivity.n);
                    C0MRZ.LIZIZ("VideoRedPacketReceiveActivity", StringBuilderCache.release(sb5));
                    finish();
                    abstractC2184481AUp2 = redPacketNormalOpenPanel;
                } else {
                    X3(new ALambdaS877S0100000_46(redPacketNormalOpenPanel, 676));
                    abstractC2184481AUp2 = redPacketNormalOpenPanel;
                }
            }
            this.f = abstractC2184481AUp2;
        } else {
            StringBuilder sb6 = StringBuilderCache.get();
            sb6.append("infoResponse invalid: ");
            C2185381AYb c2185381AYb6 = RedPacketReceiveActivity.n;
            if (c2185381AYb6 != null) {
                redPacketInfoResponse2 = c2185381AYb6.LIZJ;
            }
            sb6.append(redPacketInfoResponse2);
            C0MRZ.LIZIZ("VideoRedPacketReceiveActivity", StringBuilderCache.release(sb6));
            finish();
        }
        C2185381AYb c2185381AYb7 = RedPacketReceiveActivity.n;
        if (c2185381AYb7 != null && (redPacketInfoResponse = c2185381AYb7.LIZJ) != null && (redPacketInfoLJJLIIIJLLLLLLLZ = redPacketInfoResponse.LJJLIIIJLLLLLLLZ()) != null) {
            long dueTime = 0;
            if (redPacketInfoLJJLIIIJLLLLLLLZ.getCurUserReceivedAmount() > 0) {
                videoRedPacketStatus = VideoRedPacketStatus.HAS_RECEIVED;
            } else if (redPacketInfoLJJLIIIJLLLLLLLZ.isAllReceived() && redPacketInfoLJJLIIIJLLLLLLLZ.getCurUserReceivedAmount() <= 0) {
                dueTime = redPacketInfoLJJLIIIJLLLLLLLZ.getAllReceivedTime();
                videoRedPacketStatus = VideoRedPacketStatus.OVER;
            } else if (redPacketInfoLJJLIIIJLLLLLLLZ.isOverDue()) {
                dueTime = redPacketInfoLJJLIIIJLLLLLLLZ.getDueTime();
                videoRedPacketStatus = VideoRedPacketStatus.DUE;
            } else {
                RedPacketReceiveConditionCheckInfo conditionCheckInfo = redPacketInfoLJJLIIIJLLLLLLLZ.getConditionCheckInfo();
                if (conditionCheckInfo != null && Intrinsics.areEqual(conditionCheckInfo.getCanReceive(), Boolean.FALSE)) {
                    videoRedPacketStatus = VideoRedPacketStatus.CANT_OPEN;
                } else {
                    videoRedPacketStatus = VideoRedPacketStatus.UN_OPEN;
                }
            }
            EventBusWrapper.post(new C2185401AYd(this.s, videoRedPacketStatus, dueTime));
        }
    }

    @Override // com.ss.android.ugc.aweme.fund.redpacket.RedPacketReceiveActivity, X.C1AYC
    public final void J0(RedPacketOpenResponse openResponse, C2184541AUv fromPanelInfo) {
        Intrinsics.checkNotNullParameter(openResponse, "openResponse");
        Intrinsics.checkNotNullParameter(fromPanelInfo, "fromPanelInfo");
        super.J0(openResponse, fromPanelInfo);
        EventBusWrapper.post(new C2185401AYd(this.s, VideoRedPacketStatus.HAS_RECEIVED, 0L));
    }

    @Override // com.ss.android.ugc.aweme.fund.redpacket.RedPacketReceiveActivity, androidx.appcompat.app.AppCompatActivity, android.app.Activity, android.view.KeyEvent.Callback
    public final boolean onKeyDown(int i, KeyEvent keyEvent) {
        long interactionEventType = UserActionLancet.getInteractionEventType(i);
        if (C1261570ipE.LIZIZ() && interactionEventType > 0 && C1261510ip8.LIZ) {
            C1261570ipE.LJ(interactionEventType, System.currentTimeMillis(), VideoRedPacketReceiveActivity.class.getName(), null);
        }
        return super.onKeyDown(i, keyEvent);
    }

    @Override // com.ss.android.ugc.aweme.fund.redpacket.RedPacketReceiveActivity, X.C1AYC
    public final void p0(RedPacketOpenResponse openResponse, C2184441AUl simplePanelInfo, C2184541AUv c2184541AUv) {
        VideoRedPacketStatus videoRedPacketStatus;
        long dueTime;
        Intrinsics.checkNotNullParameter(openResponse, "openResponse");
        Intrinsics.checkNotNullParameter(simplePanelInfo, "simplePanelInfo");
        int iLJJZZI = openResponse.LJJZZI();
        RedPacketOpenStatus redPacketOpenStatus = RedPacketOpenStatus.OVER;
        if (iLJJZZI == redPacketOpenStatus.getValue()) {
            if (c2184541AUv != null) {
                super.J0(openResponse, c2184541AUv);
            }
        } else {
            super.p0(openResponse, simplePanelInfo, null);
        }
        int iLJJZZI2 = openResponse.LJJZZI();
        if (iLJJZZI2 == redPacketOpenStatus.getValue()) {
            dueTime = System.currentTimeMillis() / 1000;
            videoRedPacketStatus = VideoRedPacketStatus.OVER;
        } else if (iLJJZZI2 == RedPacketOpenStatus.DUE.getValue()) {
            RedPacketInfo redPacketInfoLJLIL = openResponse.LJLIL();
            if (redPacketInfoLJLIL != null) {
                dueTime = redPacketInfoLJLIL.getDueTime();
            } else {
                dueTime = 0;
            }
            videoRedPacketStatus = VideoRedPacketStatus.DUE;
        } else {
            videoRedPacketStatus = VideoRedPacketStatus.UN_OPEN;
            dueTime = 0;
        }
        EventBusWrapper.post(new C2185401AYd(this.s, videoRedPacketStatus, dueTime));
    }
}
