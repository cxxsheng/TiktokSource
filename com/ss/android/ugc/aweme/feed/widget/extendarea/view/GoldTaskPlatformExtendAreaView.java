package com.ss.android.ugc.aweme.feed.widget.extendarea.view;

import X.AbstractC922540a0P;
import X.AbstractC923030a1C;
import X.C0XNL;
import X.C1631590sS2;
import X.C1EWD;
import X.C921650Zyy;
import X.C923000a19;
import X.C923010a1A;
import X.C928000a9D;
import Y.ACListenerS35S0200000_22;
import Y.AConsumerS109S0100000_22;
import android.content.Context;
import android.text.TextUtils;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.android.livesdkapi.depend.model.live.Part;
import com.bytedance.android.livesdkapi.depend.model.live.PreviewExposeData;
import com.bytedance.android.livesdkapi.depend.model.live.PreviewExtendArea;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.dux.tools.ViewExtensionsKt;
import com.bytedance.lighten.loader.SmartImageView;
import com.bytedance.livesdk.preview.viewmodel.VHPreviewContext;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.live.LiveOuterService;
import com.ss.android.ugc.aweme.live.log.LiveLogParam;
import com.ss.android.ugc.aweme.live.log.LiveLogParamUtilKt;
import defpackage.v2;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import io.reactivex.schedulers.Schedulers;
import java.util.List;
import java.util.concurrent.TimeUnit;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS15S0300100_22;
import kotlin.jvm.internal.ALambdaS906S0100000_22;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes16.dex */
public final class GoldTaskPlatformExtendAreaView extends AbstractC922540a0P {
    public static final /* synthetic */ int p = 0;
    public final CompositeDisposable j;
    public List<String> k;
    public long l;

    /* renamed from: m, reason: collision with root package name */
    public C923000a19 f10186m;
    public C923010a1A n;
    public final ACListenerS35S0200000_22 o;

    @Override // X.AbstractC923030a1C
    public String getTagString() {
        return "GoldTaskPlatformExtendAreaView";
    }

    @Override // X.AbstractC923030a1C
    public final void LJ() {
        this.f = true;
        this.j.clear();
    }

    @Override // X.AbstractC923030a1C
    public final void LJIIIIZZ() {
        this.j.clear();
        SmartImageView mPreIcon = getMPreIcon();
        if (mPreIcon != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(mPreIcon, null);
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this, null);
        this.l = 0L;
        this.k = CollectionsKt__CollectionsKt.emptyList();
    }

    @Override // X.AbstractC922540a0P, X.AbstractC923030a1C
    public final void LJFF() {
        super.LJFF();
        PreviewExtendArea mExtendData = getMExtendData();
        if (mExtendData != null && Intrinsics.areEqual(mExtendData.getUseJson(), Boolean.TRUE) && this.k.size() == 3) {
            C1EWD.LIZJ(4, getTagString(), "ready createCountDownObservable");
            this.j.clear();
            long jCurrentTimeMillis = this.l - (System.currentTimeMillis() / 1000);
            if (jCurrentTimeMillis > 0) {
                C923000a19 c923000a19 = this.f10186m;
                if (c923000a19 != null) {
                    C1EWD.LIZJ(4, getTagString(), "start createCountDownObservable");
                    Disposable disposableSubscribe = C1631590sS2.LIZIZ(0L, 1L, TimeUnit.SECONDS).take(jCurrentTimeMillis).observeOn(AndroidSchedulers.mainThread()).subscribeOn(Schedulers.io()).subscribe(new AConsumerS109S0100000_22((Function1) new ALambdaS15S0300100_22(jCurrentTimeMillis, (long) this, (GoldTaskPlatformExtendAreaView) c923000a19.LJ, (TextView) this.k, (List<String>) 2), 197), new AConsumerS109S0100000_22((Function1) new ALambdaS906S0100000_22(this, 527), 197));
                    Intrinsics.checkNotNullExpressionValue(disposableSubscribe, "subscribe(...)");
                    C928000a9D.LIZ(disposableSubscribe, this.j);
                    return;
                }
                return;
            }
            setContentVisible(false);
            C1EWD.LIZJ(4, getTagString(), "fail createCountDownObservable: timeDiff is <= 0");
        }
    }

    public final void setContentMarginRight(int i) {
        ViewGroup viewGroup;
        C923000a19 c923000a19 = this.f10186m;
        if (c923000a19 == null || (viewGroup = c923000a19.LIZ) == null) {
            C923010a1A c923010a1A = this.n;
            if (c923010a1A != null) {
                viewGroup = c923010a1A.LIZ;
            } else {
                return;
            }
        }
        ViewGroup.LayoutParams layoutParams = viewGroup.getLayoutParams();
        Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
        ((ViewGroup.MarginLayoutParams) layoutParams).rightMargin = i;
        viewGroup.requestLayout();
    }

    public final void setContentVisible(boolean z) {
        ViewGroup viewGroup;
        ViewGroup viewGroup2;
        C923000a19 c923000a19 = this.f10186m;
        if (c923000a19 != null && (viewGroup2 = c923000a19.LIZ) != null) {
            ViewExtensionsKt.LJIIJJI(viewGroup2, z);
        }
        C923010a1A c923010a1A = this.n;
        if (c923010a1A != null && (viewGroup = c923010a1A.LIZ) != null) {
            ViewExtensionsKt.LJIIJJI(viewGroup, z);
        }
    }

    @Override // X.AbstractC922540a0P, X.AbstractC923030a1C, android.view.View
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.f.w.ext8.v.gol29", "com_ss_android_ugc_aweme_feed_widget_extendarea_view_GoldTaskPlatformExtendAreaView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    @Override // X.AbstractC922540a0P, X.AbstractC923030a1C
    public void setClick(PreviewExtendArea previewExtendArea) {
        Integer enableClickableArea;
        if (previewExtendArea != null && (enableClickableArea = previewExtendArea.getEnableClickableArea()) != null && enableClickableArea.intValue() == 1) {
            enableClickableArea.intValue();
            SmartImageView mPreIcon = getMPreIcon();
            if (mPreIcon != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(mPreIcon, this.o);
            }
            View mExtendContainer = getMExtendContainer();
            if (mExtendContainer != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(mExtendContainer, this.o);
            }
        }
    }

    @Override // X.AbstractC923030a1C
    public final boolean LIZIZ(PreviewExtendArea previewExtendArea) {
        List<Part> rightPart;
        List<Part> midPart;
        List<Part> bottomPart;
        List<Part> rightPart2;
        List<Part> midPart2;
        PreviewExtendArea data = getData();
        List<Part> bottomPart2 = null;
        if (data != null) {
            rightPart = data.getRightPart();
        } else {
            rightPart = null;
        }
        String strLIZLLL = AbstractC923030a1C.LIZLLL(rightPart);
        if (data != null) {
            midPart = data.getMidPart();
        } else {
            midPart = null;
        }
        String strLIZLLL2 = AbstractC923030a1C.LIZLLL(midPart);
        if (data != null) {
            bottomPart = data.getBottomPart();
        } else {
            bottomPart = null;
        }
        String strLIZLLL3 = AbstractC923030a1C.LIZLLL(bottomPart);
        if (previewExtendArea != null) {
            rightPart2 = previewExtendArea.getRightPart();
        } else {
            rightPart2 = null;
        }
        String strLIZLLL4 = AbstractC923030a1C.LIZLLL(rightPart2);
        if (previewExtendArea != null) {
            midPart2 = previewExtendArea.getMidPart();
        } else {
            midPart2 = null;
        }
        String strLIZLLL5 = AbstractC923030a1C.LIZLLL(midPart2);
        if (previewExtendArea != null) {
            bottomPart2 = previewExtendArea.getBottomPart();
        }
        String strLIZLLL6 = AbstractC923030a1C.LIZLLL(bottomPart2);
        if (TextUtils.equals(strLIZLLL, strLIZLLL4) && TextUtils.equals(strLIZLLL2, strLIZLLL5) && TextUtils.equals(strLIZLLL3, strLIZLLL6)) {
            return true;
        }
        return false;
    }

    @Override // X.AbstractC922540a0P
    public final void LJIIJ(Room room) {
        String passThroughJson;
        PreviewExposeData previewExposeData;
        PreviewExtendArea previewExtend;
        super.LJIIJ(room);
        Aweme mAweme = getMAweme();
        if (mAweme == null) {
            return;
        }
        if (room == null || (previewExposeData = room.exposeData) == null || (previewExtend = previewExposeData.getPreviewExtend()) == null || (passThroughJson = previewExtend.getPassThroughJson()) == null) {
            passThroughJson = "{}";
        }
        JSONObject jSONObject = new JSONObject(passThroughJson);
        LiveLogParam liveLogParamLJFF = LiveLogParamUtilKt.LJFF(mAweme);
        liveLogParamLJFF.LIZ = "homepage_hot";
        liveLogParamLJFF.LIZIZ = "live_cell";
        liveLogParamLJFF.LJ = "click";
        liveLogParamLJFF.LIZJ("icon_name", "gem_task");
        liveLogParamLJFF.LIZJ("icon_position", "feed_task_banner");
        liveLogParamLJFF.LIZJ("task_key", jSONObject.optString("task_key"));
        LiveOuterService.LLLLLLIL().LLIIIJ();
        C921650Zyy.LIZ.LIZIZ("livesdk_gem_icon_show", liveLogParamLJFF);
    }

    public final void LJIIJJI(DuxTextView duxTextView, Part part) {
        duxTextView.setText(LIZJ(CollectionsKt__CollectionsJVMKt.listOf(part), duxTextView, false, 0));
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public GoldTaskPlatformExtendAreaView(int i, Context context, VHPreviewContext vHPreviewContext) {
        super(i, context, vHPreviewContext);
        Intrinsics.checkNotNullParameter(context, "context");
        this.j = new CompositeDisposable();
        this.k = CollectionsKt__CollectionsKt.emptyList();
        setMExtendContainer(this);
        this.o = new ACListenerS35S0200000_22(this, vHPreviewContext, 33);
    }

    /* JADX WARN: Removed duplicated region for block: B:30:0x00f5 A[Catch: JSONException -> 0x01c2, TryCatch #0 {JSONException -> 0x01c2, blocks: (B:28:0x00e5, B:31:0x00f9, B:33:0x0103, B:36:0x010b, B:30:0x00f5), top: B:60:0x00e5 }] */
    @Override // X.AbstractC923030a1C
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZ(com.bytedance.android.livesdkapi.depend.model.live.PreviewExtendArea r13, com.ss.android.ugc.aweme.feed.model.Aweme r14, java.lang.String r15) throws java.lang.Throwable {
        /*
            Method dump skipped, instructions count: 511
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.feed.widget.extendarea.view.GoldTaskPlatformExtendAreaView.LIZ(com.bytedance.android.livesdkapi.depend.model.live.PreviewExtendArea, com.ss.android.ugc.aweme.feed.model.Aweme, java.lang.String):void");
    }
}
