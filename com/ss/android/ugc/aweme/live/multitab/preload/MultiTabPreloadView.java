package com.ss.android.ugc.aweme.live.multitab.preload;

import X.C0XNL;
import X.C0ZP4;
import X.C0ZP5;
import X.C0ZP6;
import X.C0ZTH;
import X.C0ZTI;
import X.C0ZUU;
import X.C14HE;
import X.C1621630sBy;
import X.C903530ZPw;
import X.C903750ZQs;
import X.C905040ZVr;
import X.C913390Zle;
import X.C913410Zlg;
import X.C913420Zlh;
import android.content.Context;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.GlobalProxyLancet;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.feed.tabviewmodel.LiveMultiTabOptConfig;
import com.bytedance.android.livesdkapi.roomplayer.ILivePlayerClient;
import com.bytedance.android.livesdkapi.roomplayer.LivePlayerView;
import com.bytedance.android.livesdkapi.view.IRenderView;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.drawable.DoubleColorBallAnimationView;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.facebook.drawee.view.SimpleDraweeView;
import com.ss.android.ugc.aweme.live.utils.LiveScreenUtils;
import defpackage.v2;
import java.util.Map;
import kotlin.Lazy;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;

/* loaded from: classes16.dex */
public final class MultiTabPreloadView extends FrameLayout implements C0ZTH, C0ZTI {
    public static final C0ZP5 g;
    public final /* synthetic */ C913420Zlh a;
    public LivePlayerView b;
    public final SimpleDraweeView c;
    public final FrameLayout d;
    public final DoubleColorBallAnimationView e;
    public final boolean f;

    @Override // X.C0ZTI
    public Map<String, Object> getLogInfo() {
        return this.a.getLogInfo();
    }

    @Override // X.C0ZTH
    public View getView() {
        return this;
    }

    private final int getVSTopMargin() {
        return C905040ZVr.LJIIIIZZ();
    }

    static {
        C0ZP5 c0zp5 = C0ZP4.LIZ;
        g = C0ZP6.LIZ("live_room_wrapper_player");
    }

    private final int getScreenHeight() {
        Lazy lazy = LiveScreenUtils.LIZ;
        return LiveScreenUtils.LIZIZ(getContext());
    }

    private final int getScreenWidth() {
        Lazy lazy = LiveScreenUtils.LIZ;
        return LiveScreenUtils.LIZLLL(getContext());
    }

    public final void LJ() throws JSONException {
        C903530ZPw c903530ZPwContext;
        C0ZP4 c0zp4;
        C0ZP4 c0zp42;
        C0ZP4 c0zp43;
        LivePlayerView livePlayerView;
        ILivePlayerClient client;
        ILivePlayerClient client2;
        C903530ZPw c903530ZPwContext2;
        ILivePlayerClient client3;
        C903530ZPw c903530ZPwContext3;
        ILivePlayerClient client4;
        LivePlayerView livePlayerView2 = this.b;
        C0ZP4 c0zp44 = null;
        if (livePlayerView2 != null && (client4 = livePlayerView2.getClient()) != null) {
            c903530ZPwContext = client4.context();
        } else {
            c903530ZPwContext = null;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("player createScene(");
        if (c903530ZPwContext != null) {
            c0zp4 = c903530ZPwContext.LIZIZ;
        } else {
            c0zp4 = null;
        }
        sb.append(c0zp4);
        sb.append("), useScene(");
        if (c903530ZPwContext != null) {
            c0zp42 = c903530ZPwContext.LIZJ;
        } else {
            c0zp42 = null;
        }
        sb.append(c0zp42);
        sb.append(')');
        C913410Zlg.LIZ(this, "MultiTabPreloadView", "stopPreLoad", StringBuilderCache.release(sb));
        LivePlayerView livePlayerView3 = this.b;
        if (livePlayerView3 != null && (client3 = livePlayerView3.getClient()) != null && (c903530ZPwContext3 = client3.context()) != null) {
            c0zp43 = c903530ZPwContext3.LIZIZ;
        } else {
            c0zp43 = null;
        }
        LivePlayerView livePlayerView4 = this.b;
        if (livePlayerView4 != null && (client2 = livePlayerView4.getClient()) != null && (c903530ZPwContext2 = client2.context()) != null) {
            c0zp44 = c903530ZPwContext2.LIZJ;
        }
        if (Intrinsics.areEqual(c0zp43, c0zp44) && (livePlayerView = this.b) != null && (client = livePlayerView.getClient()) != null) {
            client.release();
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.l.mul.pre1.MultiTabPreloadView", "com_ss_android_ugc_aweme_live_multitab_preload_MultiTabPreloadView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public final void LIZIZ(String str) {
        int i;
        Context context = getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        this.b = new LivePlayerView(context, new C903750ZQs(g, str, null, true, false, false, IRenderView.RenderViewType.KEEP_TEXTURE_RENDER_VIEW, false, 1876));
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, -1);
        layoutParams.gravity = 17;
        LivePlayerView livePlayerView = this.b;
        if (livePlayerView != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(livePlayerView, layoutParams);
            livePlayerView.getRenderView().setLayoutParams(layoutParams);
            if (C0ZUU.LIZIZ()) {
                i = 0;
            } else {
                i = 2;
            }
            livePlayerView.setScaleType(i);
        }
        FrameLayout frameLayout = this.d;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(frameLayout);
        frameLayout.addView(this.b);
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0024  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZJ(com.bytedance.android.livesdkapi.depend.model.live.Room r7) {
        /*
            r6 = this;
            if (r7 != 0) goto L3
            return
        L3:
            boolean r0 = r7.isLiveTypeAudio()
            if (r0 == 0) goto La
            return
        La:
            boolean r0 = r6.f
            if (r0 == 0) goto L24
            com.bytedance.android.livesdkapi.roomplayer.LivePlayerView r0 = r6.b
            if (r0 == 0) goto L40
            X.0ZQs r0 = r0.getConfig()
            if (r0 == 0) goto L40
            java.lang.String r1 = r0.LIZIZ
        L1a:
            java.lang.String r0 = r7.getIdStr()
            boolean r0 = android.text.TextUtils.equals(r1, r0)
            if (r0 != 0) goto L30
        L24:
            java.lang.String r1 = r7.getIdStr()
            java.lang.String r0 = "<get-idStr>(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r0)
            r6.LIZIZ(r1)
        L30:
            java.lang.String r0 = r7.getCompoundStreamData()
            java.lang.String r5 = "MultiTabPreloadView"
            java.lang.String r4 = "prePreview"
            if (r0 != 0) goto L42
            java.lang.String r0 = "stream_url is null"
            X.C913410Zlg.LIZIZ(r6, r5, r4, r0)
            return
        L40:
            r1 = 0
            goto L1a
        L42:
            com.bytedance.android.livesdkapi.roomplayer.LiveRequest$Builder r2 = new com.bytedance.android.livesdkapi.roomplayer.LiveRequest$Builder
            r2.<init>()
            java.lang.String r1 = r7.getCompoundStreamData()
            java.lang.String r0 = "getCompoundStreamData(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r0)
            r2.streamData(r1)
            com.bytedance.android.livesdkapi.depend.model.live.LiveMode r1 = r7.getStreamType()
            java.lang.String r0 = "getStreamType(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r0)
            com.bytedance.android.livesdkapi.model.LiveStreamType r0 = X.C0ZTC.LIZ(r1)
            r2.LIZJ(r0)
            r0 = 1
            r2.mute(r0)
            com.bytedance.android.livesdkapi.roomplayer.LiveRequest r3 = r2.build()
            com.bytedance.android.livesdkapi.roomplayer.LivePlayerView r0 = r6.b
            if (r0 == 0) goto L7f
            com.bytedance.android.livesdkapi.roomplayer.ILivePlayerClient r2 = r0.getClient()
            if (r2 == 0) goto L7f
            kotlin.jvm.internal.ALambdaS495S0200000_22 r1 = new kotlin.jvm.internal.ALambdaS495S0200000_22
            r0 = 114(0x72, float:1.6E-43)
            r1.<init>(r6, r7, r0)
            r2.stream(r3, r1)
        L7f:
            java.lang.String r0 = ""
            X.C913410Zlg.LIZ(r6, r5, r4, r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.live.multitab.preload.MultiTabPreloadView.LIZJ(com.bytedance.android.livesdkapi.depend.model.live.Room):void");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:18:0x005a  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0078  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x00ca  */
    /* JADX WARN: Type inference failed for: r5v5, types: [com.bytedance.android.live.api.IImageModel] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZLLL(com.bytedance.android.livesdkapi.depend.model.live.Room r9) {
        /*
            r8 = this;
            if (r9 != 0) goto L3
            return
        L3:
            boolean r0 = r9.isMergeVSRoom()
            r5 = 0
            if (r0 == 0) goto Lb8
            com.bytedance.android.live.base.model.user.User r0 = r9.getOwner()
            if (r0 == 0) goto Lca
            com.bytedance.android.live.base.model.ImageModel r6 = r0.getAvatarLarge()
        L14:
            boolean r0 = r9.isMergeVSRoom()
            if (r0 == 0) goto Lb4
            com.bytedance.android.livesdkapi.depend.model.live.episode.EpisodeExtraInfo r0 = r9.episodeExtra
            if (r0 == 0) goto L76
            com.bytedance.android.live.api.IImageModel r5 = r0.previewBackground
        L20:
            if (r5 == 0) goto L76
            com.ss.android.ugc.aweme.base.model.UrlModel r1 = new com.ss.android.ugc.aweme.base.model.UrlModel
            r1.<init>()
            java.util.List r0 = r5.getUrls()
            r1.setUrlList(r0)
            java.lang.String r0 = r5.getUri()
            r1.setUri(r0)
            com.facebook.drawee.view.SimpleDraweeView r0 = r8.c
            com.ss.android.ugc.aweme.base.FrescoHelper.LIZJ(r0, r1)
        L3a:
            com.bytedance.dux.drawable.DoubleColorBallAnimationView r1 = r8.e
            r0 = 8
            r1.setVisibility(r0)
            com.facebook.drawee.view.SimpleDraweeView r1 = r8.c
            r0 = 0
            r1.setVisibility(r0)
            android.widget.FrameLayout r1 = r8.d
            r0 = 1008981770(0x3c23d70a, float:0.01)
            r1.setAlpha(r0)
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "coverInfo:"
            r1.append(r0)
            if (r5 == 0) goto L5b
            r6 = r5
        L5b:
            r1.append(r6)
            java.lang.String r2 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            java.lang.String r1 = "MultiTabPreloadView"
            java.lang.String r0 = "preloadCover"
            X.C913410Zlg.LIZ(r8, r1, r0, r2)
            java.lang.String r1 = r9.getIdStr()
            java.lang.String r0 = "<get-idStr>(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r0)
            r8.LIZIZ(r1)
            return
        L76:
            if (r6 == 0) goto L3a
            int r7 = r8.getScreenHeight()
            int r2 = r8.getScreenWidth()
            float r4 = (float) r2
            r0 = 1065353216(0x3f800000, float:1.0)
            float r4 = r4 * r0
            float r0 = (float) r7
            float r4 = r4 / r0
            com.ss.android.ugc.aweme.base.model.UrlModel r3 = new com.ss.android.ugc.aweme.base.model.UrlModel
            r3.<init>()
            java.util.List<java.lang.String> r0 = r6.mUrls
            r3.setUrlList(r0)
            java.lang.String r0 = r6.getUri()
            r3.setUri(r0)
            boolean r0 = X.C0ZUU.LIZ()
            if (r0 != 0) goto La8
            com.facebook.drawee.view.SimpleDraweeView r1 = r8.c
            X.0wDX r0 = new X.0wDX
            r0.<init>(r4)
            com.ss.android.ugc.aweme.base.FrescoHelper.LIZLLL(r1, r3, r2, r7, r0)
            goto L3a
        La8:
            com.facebook.drawee.view.SimpleDraweeView r2 = r8.c
            X.0wDX r1 = new X.0wDX
            r1.<init>(r4)
            r0 = -1
            com.ss.android.ugc.aweme.base.FrescoHelper.LIZLLL(r2, r3, r0, r0, r1)
            goto L3a
        Lb4:
            com.bytedance.android.live.base.model.ImageModel r5 = r9.background
            goto L20
        Lb8:
            com.bytedance.android.live.base.model.ImageModel r6 = r9.getCover()
            if (r6 != 0) goto L14
            com.bytedance.android.live.base.model.user.User r0 = r9.getOwner()
            if (r0 == 0) goto Lca
            com.bytedance.android.live.base.model.ImageModel r6 = r0.getAvatarLarge()
            goto L14
        Lca:
            r6 = r5
            goto L14
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.live.multitab.preload.MultiTabPreloadView.LIZLLL(com.bytedance.android.livesdkapi.depend.model.live.Room):void");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MultiTabPreloadView(Context context, int i) {
        super(context, null, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        this.a = C913410Zlg.LIZJ(i);
        this.f = LiveMultiTabOptConfig.LJI.getValue().LIZ();
        DoubleColorBallAnimationView doubleColorBallAnimationView = new DoubleColorBallAnimationView(context, null, "MultiTabPreloadView");
        this.e = doubleColorBallAnimationView;
        addView(doubleColorBallAnimationView, new FrameLayout.LayoutParams(C1621630sBy.LIZJ(36.0f), C1621630sBy.LIZJ(36.0f), 17));
        SimpleDraweeView simpleDraweeView = new SimpleDraweeView(context);
        this.c = simpleDraweeView;
        addView(simpleDraweeView, new FrameLayout.LayoutParams(-1, -1));
        FrameLayout frameLayout = new FrameLayout(context);
        this.d = frameLayout;
        addView(frameLayout, new FrameLayout.LayoutParams(-1, -1));
        doubleColorBallAnimationView.setVisibility(8);
        simpleDraweeView.setVisibility(8);
    }

    public final void LIZ(Room room, Pair<Integer, Integer> pair) {
        ViewGroup.MarginLayoutParams marginLayoutParams;
        int iLIZIZ;
        FrameLayout.LayoutParams layoutParams;
        if (pair == null) {
            return;
        }
        int iIntValue = pair.getFirst().intValue();
        int iIntValue2 = pair.getSecond().intValue();
        C913390Zle.LIZJ(getContext());
        ViewGroup.LayoutParams layoutParams2 = this.d.getLayoutParams();
        if ((layoutParams2 instanceof ViewGroup.MarginLayoutParams) && (marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams2) != null) {
            if (iIntValue > iIntValue2) {
                int screenWidth = getScreenWidth();
                marginLayoutParams.width = screenWidth;
                marginLayoutParams.height = (int) (screenWidth * (iIntValue2 / iIntValue));
                if ((marginLayoutParams instanceof FrameLayout.LayoutParams) && (layoutParams = (FrameLayout.LayoutParams) marginLayoutParams) != null) {
                    layoutParams.gravity = 1;
                }
                if (room.isMergeVSRoom()) {
                    iLIZIZ = getVSTopMargin();
                } else if (C14HE.LJIIJJI() == 0) {
                    iLIZIZ = C905040ZVr.LIZIZ() + LiveScreenUtils.LJ();
                } else {
                    iLIZIZ = C905040ZVr.LIZIZ();
                }
                marginLayoutParams.topMargin = iLIZIZ;
                return;
            }
            LivePlayerView livePlayerView = this.b;
            if (livePlayerView != null) {
                livePlayerView.setScaleType(2);
            }
            marginLayoutParams.width = -1;
            marginLayoutParams.height = -1;
            marginLayoutParams.topMargin = 0;
        }
    }
}
