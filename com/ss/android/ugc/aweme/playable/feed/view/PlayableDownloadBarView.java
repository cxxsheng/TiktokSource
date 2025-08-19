package com.ss.android.ugc.aweme.playable.feed.view;

import X.C0XNL;
import X.C190M;
import X.C19I5;
import X.C19I8;
import X.C19IA;
import X.C19IM;
import Y.ACListenerS41S0300000_44;
import android.content.Context;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.TransitionDrawable;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.widget.Button;
import android.widget.FrameLayout;
import android.widget.ProgressBar;
import androidx.core.content.ContextCompat;
import androidx.core.view.AccessibilityDelegateCompat;
import androidx.core.view.ViewCompat;
import androidx.core.view.accessibility.AccessibilityNodeInfoCompat;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.download.api.download.DownloadController;
import com.ss.android.download.api.download.DownloadModel;
import com.ss.android.download.api.download.DownloadStatusChangeListener;
import com.ss.android.download.api.model.DeepLink;
import com.ss.android.download.api.model.DownloadShortInfo;
import com.ss.android.download.api.model.QuickAppModel;
import com.ss.android.downloadad.api.download.AdDownloadController;
import com.ss.android.downloadad.api.download.AdDownloadModel;
import com.ss.android.downloadlib.TTDownloader;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.ad.download.AppDownloadServiceDelegate;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAd;
import com.ss.android.ugc.aweme.feed.model.playable.DownloadInfo;
import com.ss.android.ugc.aweme.feed.model.playable.MaskModel;
import com.ss.android.ugc.aweme.feed.model.playable.TransformInfo;
import com.ss.android.ugc.aweme.setting.CameraPositionSearchWaitTime;
import defpackage.v2;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS333S0000000_35;
import kotlin.jvm.internal.ALambdaS875S0100000_44;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes40.dex */
public final class PlayableDownloadBarView extends FrameLayout implements DownloadStatusChangeListener {
    public int a;
    public String b;
    public long c;
    public final Lazy d;
    public Function1<? super Integer, Unit> e;
    public int f;
    public C190M g;
    public View.OnClickListener h;
    public Drawable i;
    public final Lazy j;
    public final Lazy k;
    public AwemeRawAd l;

    public final int getDownloadStatus() {
        return this.f;
    }

    private final JSONObject getAdExtraData() {
        return (JSONObject) this.d.getValue();
    }

    private final DmtTextView getDownloadDescriptionTextView() {
        return (DmtTextView) this.k.getValue();
    }

    private final ProgressBar getDownloadProgressBar() {
        return (ProgressBar) this.j.getValue();
    }

    public final int getToken() {
        ProgressBar downloadProgressBar = getDownloadProgressBar();
        if (downloadProgressBar != null) {
            return downloadProgressBar.hashCode();
        }
        return 0;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        TTDownloader.inst(getContext()).unbind(this.b, getToken());
    }

    @Override // com.ss.android.download.api.download.DownloadStatusChangeListener
    public final void onIdle() {
        setDownloadStatus(0);
        ProgressBar downloadProgressBar = getDownloadProgressBar();
        if (downloadProgressBar != null) {
            downloadProgressBar.setProgress(this.a);
        }
        DmtTextView downloadDescriptionTextView = getDownloadDescriptionTextView();
        if (downloadDescriptionTextView != null) {
            downloadDescriptionTextView.setText(this.g.LIZ);
        }
    }

    public final void LIZJ() {
        Drawable drawable = ContextCompat.getDrawable(getContext(), R.drawable.__res_0x7f08518d);
        if (drawable == null) {
            return;
        }
        TransitionDrawable transitionDrawable = new TransitionDrawable(new Drawable[]{new ColorDrawable(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#14FFFFFF")), drawable});
        ProgressBar downloadProgressBar = getDownloadProgressBar();
        if (downloadProgressBar != null) {
            downloadProgressBar.setProgressDrawable(transitionDrawable);
        }
        transitionDrawable.setCrossFadeEnabled(true);
        transitionDrawable.startTransition(CameraPositionSearchWaitTime.DEFAULT);
    }

    /* JADX WARN: Removed duplicated region for block: B:30:0x007c A[LOOP:1: B:28:0x0076->B:30:0x007c, LOOP_END] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final com.ss.android.download.api.download.DownloadEventConfig getEventConfigure() throws org.json.JSONException {
        /*
            r10 = this;
            com.ss.android.ugc.aweme.feed.model.AwemeRawAd r0 = r10.l
            r9 = 0
            r1 = 1
            if (r0 == 0) goto L3d
            boolean r0 = r0.isFeedPlayable()
            if (r0 != r1) goto L3d
            r0 = 1
        Ld:
            java.lang.String r6 = "keys(...)"
            if (r0 == 0) goto L3f
            int r0 = r10.a
            if (r0 != 0) goto L38
            org.json.JSONObject r4 = X.C19IA.LIZ()
        L19:
            java.util.Iterator r3 = r4.keys()
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r3, r6)
        L20:
            boolean r0 = r3.hasNext()
            if (r0 == 0) goto Lc2
            java.lang.Object r2 = r3.next()
            java.lang.String r2 = (java.lang.String) r2
            org.json.JSONObject r1 = r10.getAdExtraData()
            java.lang.Object r0 = r4.get(r2)
            r1.put(r2, r0)
            goto L20
        L38:
            org.json.JSONObject r4 = X.C19IA.LIZIZ()
            goto L19
        L3d:
            r0 = 0
            goto Ld
        L3f:
            com.ss.android.ugc.aweme.feed.model.AwemeRawAd r0 = r10.l
            if (r0 == 0) goto Lc2
            boolean r0 = r0.isInteractiveVideo()
            if (r0 != r1) goto Lc2
            int r0 = r10.a
            java.lang.String r7 = "click_type"
            java.lang.String r8 = "item_type"
            java.lang.String r3 = "item_id"
            r2 = 0
            if (r0 != 0) goto L8e
            com.ss.android.ugc.aweme.feed.model.AwemeRawAd r0 = r10.l
            X.19I5 r1 = X.C19IM.LIZJ(r0)
            if (r1 == 0) goto Lc2
            org.json.JSONObject r5 = r1.LIZ(r2)
            java.lang.String r0 = r1.LJIILL
            r5.put(r3, r0)
            java.lang.Integer r0 = r1.LJIILLIIL
            r5.put(r8, r0)
            java.lang.String r0 = r1.LJIILIIL
            r5.put(r7, r0)
        L6f:
            java.util.Iterator r3 = r5.keys()
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r3, r6)
        L76:
            boolean r0 = r3.hasNext()
            if (r0 == 0) goto Lc2
            java.lang.Object r2 = r3.next()
            java.lang.String r2 = (java.lang.String) r2
            org.json.JSONObject r1 = r10.getAdExtraData()
            java.lang.Object r0 = r5.get(r2)
            r1.put(r2, r0)
            goto L76
        L8e:
            com.ss.android.ugc.aweme.feed.model.AwemeRawAd r0 = r10.l
            X.19I5 r4 = X.C19IM.LIZJ(r0)
            if (r4 == 0) goto Lc2
            org.json.JSONObject r5 = r4.LIZ(r2)
            java.lang.String r0 = r4.LJIILL
            r5.put(r3, r0)
            java.lang.Integer r0 = r4.LJIILLIIL
            r5.put(r8, r0)
            java.lang.String r0 = r4.LJIILIIL
            r5.put(r7, r0)
            java.lang.String r1 = "background_show_reason"
            int r0 = r4.LJIJ
            r5.put(r1, r0)
            java.lang.String r0 = "background_show_type"
            r5.put(r0, r9)
            long r2 = java.lang.System.currentTimeMillis()
            long r0 = r4.LJIJI
            long r2 = r2 - r0
            java.lang.String r0 = "background_stay_duration"
            r5.put(r0, r2)
            goto L6f
        Lc2:
            int r0 = r10.a
            if (r0 != 0) goto Le2
            java.lang.String r2 = "draw_ad"
        Lc8:
            com.ss.android.ugc.aweme.ad.download.api.IAdAppDownloadService r0 = com.ss.android.ugc.aweme.ad.download.AppDownloadServiceDelegate.LJIIL()
            X.12Ic r0 = r0.getDownloadDepend()
            java.lang.String r1 = "playable"
            org.json.JSONObject r3 = r10.getAdExtraData()
            r4 = 1
            r5 = r4
            com.ss.android.downloadad.api.download.AdDownloadEventConfig r1 = r0.LJ(r1, r2, r3, r4, r5)
            java.lang.String r0 = "createAdDownloadEvent(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r0)
            return r1
        Le2:
            java.lang.String r2 = "background_ad"
            goto Lc8
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.playable.feed.view.PlayableDownloadBarView.getEventConfigure():com.ss.android.download.api.download.DownloadEventConfig");
    }

    public final void setDownloadStatusListener(Function1<? super Integer, Unit> function1) {
        this.e = function1;
    }

    public final void setProgressDrawable(Drawable drawable) {
        this.i = drawable;
    }

    private final void setDownloadStatus(int i) {
        this.f = i;
        Function1<? super Integer, Unit> function1 = this.e;
        if (function1 != null) {
            function1.invoke(Integer.valueOf(i));
        }
    }

    public final void setDownloadDescriptionTextViewTextSize(float f) {
        DmtTextView downloadDescriptionTextView = getDownloadDescriptionTextView();
        if (downloadDescriptionTextView != null) {
            downloadDescriptionTextView.setTextSize(1, f);
        }
    }

    public final void setProcess(int i) {
        ProgressBar downloadProgressBar = getDownloadProgressBar();
        if (downloadProgressBar != null) {
            downloadProgressBar.setProgress(i);
        }
    }

    @Override // com.ss.android.download.api.download.DownloadStatusChangeListener
    public final void onInstalled(DownloadShortInfo downloadShortInfo) {
        setDownloadStatus(5);
        ProgressBar downloadProgressBar = getDownloadProgressBar();
        if (downloadProgressBar != null) {
            downloadProgressBar.setProgress(100);
        }
        DmtTextView downloadDescriptionTextView = getDownloadDescriptionTextView();
        if (downloadDescriptionTextView != null) {
            downloadDescriptionTextView.setText(this.g.LIZLLL);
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.pla5.f.v.PlayableDownloadBarView", "com_ss_android_ugc_aweme_playable_feed_view_PlayableDownloadBarView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    @Override // com.ss.android.download.api.download.DownloadStatusChangeListener
    public final void onDownloadFailed(DownloadShortInfo downloadShortInfo) throws JSONException {
        Integer numValueOf;
        boolean z;
        C19I5 c19i5LIZJ;
        String string;
        String string2;
        setDownloadStatus(2);
        ProgressBar downloadProgressBar = getDownloadProgressBar();
        if (downloadProgressBar != null) {
            downloadProgressBar.setProgress(100);
        }
        DmtTextView downloadDescriptionTextView = getDownloadDescriptionTextView();
        if (downloadDescriptionTextView != null) {
            downloadDescriptionTextView.setText(this.g.LIZJ);
        }
        JSONObject adExtraData = getAdExtraData();
        if (downloadShortInfo != null) {
            numValueOf = Integer.valueOf(downloadShortInfo.failStatus);
        } else {
            numValueOf = null;
        }
        adExtraData.put("failed_reason", numValueOf);
        AwemeRawAd awemeRawAd = this.l;
        if (awemeRawAd != null && awemeRawAd.isFeedPlayable()) {
            z = true;
        } else {
            z = false;
        }
        String str = "";
        if (z) {
            boolean z2 = C19IA.LIZ;
            if (downloadShortInfo != null && (string2 = Integer.valueOf(downloadShortInfo.failStatus).toString()) != null) {
                str = string2;
            }
            C19IA.LJI = str;
            return;
        }
        AwemeRawAd awemeRawAd2 = this.l;
        if (awemeRawAd2 == null || !awemeRawAd2.isInteractiveVideo() || (c19i5LIZJ = C19IM.LIZJ(this.l)) == null) {
            return;
        }
        if (downloadShortInfo != null && (string = Integer.valueOf(downloadShortInfo.failStatus).toString()) != null) {
            str = string;
        }
        c19i5LIZJ.LJIIZILJ = str;
    }

    @Override // com.ss.android.download.api.download.DownloadStatusChangeListener
    public final void onDownloadFinished(DownloadShortInfo downloadShortInfo) {
        boolean z;
        C19I5 c19i5LIZJ;
        setDownloadStatus(4);
        ProgressBar downloadProgressBar = getDownloadProgressBar();
        if (downloadProgressBar != null) {
            downloadProgressBar.setProgress(100);
        }
        DmtTextView downloadDescriptionTextView = getDownloadDescriptionTextView();
        if (downloadDescriptionTextView != null) {
            downloadDescriptionTextView.setText(this.g.LJ);
        }
        AwemeRawAd awemeRawAd = this.l;
        if (awemeRawAd != null && awemeRawAd.isFeedPlayable()) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            boolean z2 = C19IA.LIZ;
            C19IA.LJI = "";
            return;
        }
        AwemeRawAd awemeRawAd2 = this.l;
        if (awemeRawAd2 == null || !awemeRawAd2.isInteractiveVideo() || (c19i5LIZJ = C19IM.LIZJ(this.l)) == null) {
            return;
        }
        c19i5LIZJ.LJIIZILJ = "";
    }

    public final AdDownloadModel LIZ(AwemeRawAd awemeRawAd) {
        List<String> listEmptyList;
        String title;
        MaskModel maskModelLIZIZ = C19I8.LIZIZ(awemeRawAd);
        AdDownloadModel.Builder builder = new AdDownloadModel.Builder();
        builder.setId(this.c);
        builder.setDownloadUrl(this.b);
        builder.setIsAd(true);
        String logExtra = awemeRawAd.getLogExtra();
        String str = "";
        if (logExtra == null) {
            logExtra = "";
        }
        builder.setLogExtra(logExtra);
        String packageName = awemeRawAd.getPackageName();
        if (packageName == null) {
            packageName = "";
        }
        builder.setPackageName(packageName);
        if (maskModelLIZIZ != null && (title = maskModelLIZIZ.getTitle()) != null) {
            str = title;
        }
        builder.setAppName(str);
        builder.setDeepLink(new DeepLink(awemeRawAd.getOpenUrl(), awemeRawAd.getWebUrl(), awemeRawAd.getWebTitle()));
        QuickAppModel.Builder builder2 = new QuickAppModel.Builder();
        builder2.setOpenUrl(awemeRawAd.getQuickAppUrl());
        builder.setQuickAppModel(builder2.build());
        UrlModel clickTrackUrlList = awemeRawAd.getClickTrackUrlList();
        if (clickTrackUrlList == null || (listEmptyList = clickTrackUrlList.getUrlList()) == null) {
            listEmptyList = CollectionsKt__CollectionsKt.emptyList();
        }
        builder.setClickTrackUrl(listEmptyList);
        builder.setIsShowToast(false);
        builder.setMimeType("application/vnd.android.package-archive");
        AdDownloadModel adDownloadModelBuild = builder.build();
        Intrinsics.checkNotNullExpressionValue(adDownloadModelBuild, "build(...)");
        return adDownloadModelBuild;
    }

    @Override // com.ss.android.download.api.download.DownloadStatusChangeListener
    public final void onDownloadActive(DownloadShortInfo downloadShortInfo, int i) {
        setDownloadStatus(3);
        ProgressBar downloadProgressBar = getDownloadProgressBar();
        if (downloadProgressBar != null) {
            Drawable drawable = this.i;
            if (drawable == null) {
                drawable = ContextCompat.getDrawable(getContext(), R.drawable.__res_0x7f08518c);
            }
            downloadProgressBar.setProgressDrawable(drawable);
        }
        ProgressBar downloadProgressBar2 = getDownloadProgressBar();
        if (downloadProgressBar2 != null) {
            downloadProgressBar2.setProgress(i);
        }
        DmtTextView downloadDescriptionTextView = getDownloadDescriptionTextView();
        if (downloadDescriptionTextView != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(i);
            sb.append('%');
            downloadDescriptionTextView.setText(StringBuilderCache.release(sb));
        }
    }

    @Override // com.ss.android.download.api.download.DownloadStatusChangeListener
    public final void onDownloadPaused(DownloadShortInfo downloadShortInfo, int i) {
        setDownloadStatus(1);
        ProgressBar downloadProgressBar = getDownloadProgressBar();
        if (downloadProgressBar != null) {
            Drawable drawable = this.i;
            if (drawable == null) {
                drawable = ContextCompat.getDrawable(getContext(), R.drawable.__res_0x7f08518c);
            }
            downloadProgressBar.setProgressDrawable(drawable);
        }
        ProgressBar downloadProgressBar2 = getDownloadProgressBar();
        if (downloadProgressBar2 != null) {
            downloadProgressBar2.setProgress(i);
        }
        DmtTextView downloadDescriptionTextView = getDownloadDescriptionTextView();
        if (downloadDescriptionTextView != null) {
            downloadDescriptionTextView.setText(this.g.LIZIZ);
        }
    }

    @Override // com.ss.android.download.api.download.DownloadStatusChangeListener
    public final void onDownloadStart(DownloadModel downloadModel, DownloadController downloadController) {
        boolean z;
        C19I5 c19i5LIZJ;
        Intrinsics.checkNotNullParameter(downloadModel, "downloadModel");
        AwemeRawAd awemeRawAd = this.l;
        if (awemeRawAd != null && awemeRawAd.isFeedPlayable()) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            boolean z2 = C19IA.LIZ;
            C19IA.LJI = "";
            return;
        }
        AwemeRawAd awemeRawAd2 = this.l;
        if (awemeRawAd2 == null || !awemeRawAd2.isInteractiveVideo() || (c19i5LIZJ = C19IM.LIZJ(this.l)) == null) {
            return;
        }
        c19i5LIZJ.LJIIZILJ = "";
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PlayableDownloadBarView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "context");
        this.d = LazyKt__LazyJVMKt.lazy(AFLambdaS333S0000000_35.get$arr$(213));
        this.g = new C190M();
        LazyThreadSafetyMode lazyThreadSafetyMode = LazyThreadSafetyMode.NONE;
        this.j = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) new ALambdaS875S0100000_44(this, 457));
        this.k = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) new ALambdaS875S0100000_44(this, 456));
        LayoutInflater.from(getContext()).inflate(R.layout.__res_0x7f0d0bd8, this);
        DmtTextView downloadDescriptionTextView = getDownloadDescriptionTextView();
        if (downloadDescriptionTextView != null) {
            ViewCompat.setAccessibilityDelegate(downloadDescriptionTextView, new AccessibilityDelegateCompat() { // from class: X.0Lx6
                @Override // androidx.core.view.AccessibilityDelegateCompat
                public final void onInitializeAccessibilityNodeInfo(View host, AccessibilityNodeInfoCompat info) {
                    Intrinsics.checkNotNullParameter(host, "host");
                    Intrinsics.checkNotNullParameter(info, "info");
                    super.onInitializeAccessibilityNodeInfo(host, info);
                    info.setClassName(Button.class.getName());
                }
            });
        }
    }

    public final void LIZIZ(int i, AwemeRawAd awemeRawAd) {
        long jLongValue;
        String string;
        TransformInfo transformInfo;
        DownloadInfo downloadInfo;
        Intrinsics.checkNotNullParameter(awemeRawAd, "awemeRawAd");
        this.l = awemeRawAd;
        this.a = i;
        ProgressBar downloadProgressBar = getDownloadProgressBar();
        if (downloadProgressBar != null) {
            downloadProgressBar.setProgress(i);
        }
        MaskModel maskModelLIZIZ = C19I8.LIZIZ(awemeRawAd);
        DmtTextView downloadDescriptionTextView = getDownloadDescriptionTextView();
        if (downloadDescriptionTextView != null) {
            if (maskModelLIZIZ == null || (transformInfo = maskModelLIZIZ.getTransformInfo()) == null || (downloadInfo = transformInfo.getDownloadInfo()) == null || (string = downloadInfo.getTitle()) == null) {
                string = getContext().getResources().getString(R.string.__res_0x7f1185d4);
                Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            }
            downloadDescriptionTextView.setText(string);
        }
        String downloadUrl = awemeRawAd.getDownloadUrl();
        if (downloadUrl == null) {
            downloadUrl = "";
        }
        this.b = downloadUrl;
        Long creativeId = awemeRawAd.getCreativeId();
        if (creativeId != null) {
            jLongValue = creativeId.longValue();
        } else {
            jLongValue = 0;
        }
        this.c = jLongValue;
        TTDownloader.inst(getContext()).bind(getToken(), this, LIZ(awemeRawAd));
        AdDownloadController adDownloadControllerLJIJJ = AppDownloadServiceDelegate.LJIIL().getDownloadDepend().LJIJJ(awemeRawAd.getLinkMode(), awemeRawAd.getDownloadMode(), awemeRawAd.getLogExtra());
        Intrinsics.checkNotNullExpressionValue(adDownloadControllerLJIJJ, "createDownloadController(...)");
        DmtTextView downloadDescriptionTextView2 = getDownloadDescriptionTextView();
        if (downloadDescriptionTextView2 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(downloadDescriptionTextView2, new ACListenerS41S0300000_44(this, awemeRawAd, adDownloadControllerLJIJJ, 4));
        }
    }
}
