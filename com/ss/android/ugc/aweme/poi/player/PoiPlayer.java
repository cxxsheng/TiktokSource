package com.ss.android.ugc.aweme.poi.player;

import X.C0D6A;
import X.C0G00;
import X.C0XNL;
import X.C1002310c54;
import X.C15X3;
import X.C15X5;
import X.C15X9;
import X.C1898590zOg;
import X.C1919030zve;
import X.C20576815Wx;
import X.C20577015Wz;
import X.InterfaceC1898620zOj;
import X.InterfaceC20575915Wo;
import Y.ACListenerS79S0100000_42;
import Y.AUListenerS1S0102000_1;
import Y.AUListenerS20S0101000_1;
import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import androidx.core.content.ContextCompat;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.ugc.glue.monitor.UGCMonitor;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.poi.player.api.PlayState;
import com.ss.android.ugc.aweme.poi.player.entity.PoiMediaScene;
import com.ss.android.ugc.aweme.poi.player.entity.PoiPlayActionType;
import com.ss.android.ugc.aweme.poi.player.photo.PoiSlidesPhotosProgressBar;
import com.ss.android.ugc.aweme.poi.player.photo.SlidesPhotosView;
import com.ss.android.ugc.aweme.poi.player.photo.SlidesPhotosViewConfig;
import com.ss.android.ugc.aweme.poi.player.ui.PoiDetailPlayerActivity;
import com.ss.android.ugc.aweme.poi.player.video.PoiVideoView;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import com.xiaomi.mipush.sdk.MiPushMessage;
import com.xiaomi.mipush.sdk.PushMessageHelper;
import defpackage.v2;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.AFLambdaS340S0000000_42;
import kotlin.jvm.internal.AFLambdaS401S0000000_42;
import kotlin.jvm.internal.ALambdaS834S0100000_3;
import kotlin.jvm.internal.ALambdaS873S0100000_42;
import kotlin.jvm.internal.ALambdaS926S0100000_42;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;
import t.TimonTransmit;

/* loaded from: classes38.dex */
public final class PoiPlayer extends FrameLayout implements InterfaceC20575915Wo, InterfaceC1898620zOj {
    public final List<InterfaceC20575915Wo> a;
    public int b;
    public C20577015Wz c;
    public int d;
    public String e;
    public final Map<String, String> f;
    public boolean g;
    public boolean h;
    public Drawable i;
    public Drawable j;
    public int k;
    public PoiPlayActionType l;

    /* renamed from: m, reason: collision with root package name */
    public final Lazy f11739m;
    public PoiVideoView n;
    public final Lazy o;
    public boolean p;
    public final Lazy q;
    public final Lazy r;
    public SlidesPhotosView s;

    @Override // X.InterfaceC1898620zOj
    public final void LJ(int i, String urlStruct) {
        Intrinsics.checkNotNullParameter(urlStruct, "urlStruct");
    }

    @Override // X.InterfaceC1898620zOj
    public final void onLoading(String urlStruct) {
        Intrinsics.checkNotNullParameter(urlStruct, "urlStruct");
    }

    private final C20576815Wx getMPageChangeCallback() {
        return (C20576815Wx) this.q.getValue();
    }

    private final SlidesPhotosViewConfig getMPhotosViewConfig() {
        return (SlidesPhotosViewConfig) this.o.getValue();
    }

    private final C15X3 getMSlidesProgressCallback() {
        return (C15X3) this.r.getValue();
    }

    public final ImageView getMControllerImg() {
        return (ImageView) this.f11739m.getValue();
    }

    public final int getCurrentPosition() {
        if (this.g) {
            SlidesPhotosView slidesPhotosView = this.s;
            if (slidesPhotosView == null) {
                return 0;
            }
            return slidesPhotosView.n;
        }
        PoiVideoView poiVideoView = this.n;
        if (poiVideoView == null) {
            return 0;
        }
        return poiVideoView.LJ().getCurrentPosition();
    }

    @Override // X.InterfaceC20575915Wo
    public final void onPlayCompleted() {
        Iterator<InterfaceC20575915Wo> it = this.a.iterator();
        while (it.hasNext()) {
            it.next().onPlayCompleted();
        }
    }

    public final void LJIIJJI() {
        PoiVideoView poiVideoView;
        if (this.g) {
            if (this.h && (poiVideoView = this.n) != null) {
                poiVideoView.LJ().pause();
            }
            SlidesPhotosView slidesPhotosView = this.s;
            if (slidesPhotosView != null) {
                slidesPhotosView.f11741t.LIZ();
                slidesPhotosView.i.endFakeDrag();
                PlayState playState = slidesPhotosView.g;
                PlayState playState2 = PlayState.PLAY_STATE_PAUSED;
                if (playState != playState2) {
                    slidesPhotosView.g = playState2;
                    InterfaceC20575915Wo interfaceC20575915Wo = slidesPhotosView.c;
                    if (interfaceC20575915Wo != null) {
                        interfaceC20575915Wo.LIZJ(playState2);
                        return;
                    }
                    return;
                }
                return;
            }
            return;
        }
        PoiVideoView poiVideoView2 = this.n;
        if (poiVideoView2 == null) {
            return;
        }
        poiVideoView2.LJ().pause();
    }

    @Override // X.InterfaceC20575915Wo
    public final void onRenderStart() {
        PoiDetailPlayerActivity poiDetailPlayerActivity;
        Object objCreateFailure;
        Context context = getContext();
        if ((context instanceof PoiDetailPlayerActivity) && (poiDetailPlayerActivity = (PoiDetailPlayerActivity) context) != null) {
            try {
                if (poiDetailPlayerActivity.e == this.d) {
                    poiDetailPlayerActivity.X3(System.currentTimeMillis());
                }
                objCreateFailure = Unit.INSTANCE;
                Result.m1866constructorimpl(objCreateFailure);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.p.pl.poi66", "orenst", "java/lang/Throwable", ProfileManager.VERSION);
                objCreateFailure = ResultKt.createFailure(th);
                Result.m1866constructorimpl(objCreateFailure);
            }
            Result.m1865boximpl(objCreateFailure);
        }
    }

    public final void setPauseShowDuration(int i) {
        this.k = i;
    }

    public final void setPauseDrawable(Drawable pauseDrawable) {
        Intrinsics.checkNotNullParameter(pauseDrawable, "pauseDrawable");
        this.j = pauseDrawable;
    }

    public final void setPlayDrawable(Drawable playDrawable) {
        Intrinsics.checkNotNullParameter(playDrawable, "playDrawable");
        this.i = playDrawable;
    }

    public final void setPauseDrawable(int i) {
        this.j = ContextCompat.getDrawable(getContext(), i);
    }

    public final void setPlayDrawable(int i) {
        this.i = ContextCompat.getDrawable(getContext(), i);
    }

    public void setMute(boolean z) {
        PoiVideoView poiVideoView;
        if ((this.g && !this.h) || (poiVideoView = this.n) == null) {
            return;
        }
        poiVideoView.LJ().setMute(z);
    }

    public final void LJIIJ(C20577015Wz c20577015Wz) {
        if (this.n == null) {
            PoiVideoView poiVideoView = new PoiVideoView(this);
            if (!this.g) {
                poiVideoView.b = this;
            }
            this.n = poiVideoView;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this, new ACListenerS79S0100000_42(this, 52));
        PoiVideoView poiVideoView2 = this.n;
        if (poiVideoView2 != null) {
            poiVideoView2.LIZ(0, new ViewGroup.LayoutParams(-1, -1));
        }
        PoiVideoView poiVideoView3 = this.n;
        if (poiVideoView3 != null) {
            poiVideoView3.LIZLLL(c20577015Wz);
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.p.pl.poi66", "com_ss_android_ugc_aweme_poi_player_PoiPlayer_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public void setLoop(boolean z) {
        PoiVideoView poiVideoView;
        if (this.g) {
            SlidesPhotosView slidesPhotosView = this.s;
            if (slidesPhotosView != null) {
                SlidesPhotosViewConfig mPhotosViewConfig = getMPhotosViewConfig();
                mPhotosViewConfig.setEnableLoop(z);
                slidesPhotosView.e = mPhotosViewConfig;
                slidesPhotosView.LIZIZ();
            }
            if (this.h && (poiVideoView = this.n) != null) {
                poiVideoView.LJ().setLoop(z);
                return;
            }
            return;
        }
        PoiVideoView poiVideoView2 = this.n;
        if (poiVideoView2 == null) {
            return;
        }
        poiVideoView2.LJ().setLoop(z);
    }

    public final void LJIIL(PoiPlayActionType actionType) {
        PoiVideoView poiVideoView;
        Intrinsics.checkNotNullParameter(actionType, "actionType");
        this.l = actionType;
        if (this.g) {
            if (this.h && (poiVideoView = this.n) != null) {
                poiVideoView.LJ().play();
            }
            SlidesPhotosView slidesPhotosView = this.s;
            if (slidesPhotosView != null) {
                if (slidesPhotosView.f11741t.h) {
                    slidesPhotosView.f11741t.LIZJ();
                    PlayState playState = slidesPhotosView.g;
                    PlayState playState2 = PlayState.PLAY_STATE_PLAYING;
                    if (playState != playState2) {
                        slidesPhotosView.g = playState2;
                        InterfaceC20575915Wo interfaceC20575915Wo = slidesPhotosView.c;
                        if (interfaceC20575915Wo != null) {
                            interfaceC20575915Wo.LIZJ(playState2);
                            return;
                        }
                        return;
                    }
                    return;
                }
                SlidesPhotosView.LJFF(slidesPhotosView);
                if (slidesPhotosView.e.getAutoPlayEnabled()) {
                    slidesPhotosView.q = false;
                    slidesPhotosView.f11741t.LJI(slidesPhotosView.e.getPhotoPlayDuration(), true, false, false);
                    PlayState playState3 = slidesPhotosView.g;
                    PlayState playState4 = PlayState.PLAY_STATE_PLAYING;
                    if (playState3 == playState4) {
                        return;
                    }
                    slidesPhotosView.g = playState4;
                    InterfaceC20575915Wo interfaceC20575915Wo2 = slidesPhotosView.c;
                    if (interfaceC20575915Wo2 == null) {
                        return;
                    }
                    interfaceC20575915Wo2.LIZJ(playState4);
                    return;
                }
                SlidesPhotosView.LIZLLL(slidesPhotosView, slidesPhotosView.n, 100.0f, 100.0f, 0L, false, 24);
                return;
            }
            return;
        }
        PoiVideoView poiVideoView2 = this.n;
        if (poiVideoView2 == null) {
            return;
        }
        poiVideoView2.LJ().play();
    }

    @Override // X.InterfaceC20575915Wo
    public final void onError(Throwable throwable) {
        String strLIZLLL;
        C0D6A c0d6aLJI;
        List<String> listLIZ;
        Intrinsics.checkNotNullParameter(throwable, "throwable");
        ALog.e("PoiPlayer", "onError", throwable);
        Pair[] pairArr = new Pair[4];
        pairArr[0] = TuplesKt.to("error", throwable.getMessage());
        pairArr[1] = TuplesKt.to(PushMessageHelper.ERROR_TYPE, "player");
        C20577015Wz c20577015Wz = this.c;
        String string = null;
        if (c20577015Wz != null) {
            strLIZLLL = c20577015Wz.LIZLLL();
        } else {
            strLIZLLL = null;
        }
        pairArr[2] = TuplesKt.to("curr_media_id", strLIZLLL);
        C20577015Wz c20577015Wz2 = this.c;
        if (c20577015Wz2 != null && (c0d6aLJI = c20577015Wz2.LJI()) != null && (listLIZ = c0d6aLJI.LIZ()) != null) {
            string = listLIZ.toString();
        }
        pairArr[3] = TuplesKt.to("poi_media_url", string);
        Map mapMutableMapOf = MapsKt__MapsKt.mutableMapOf(pairArr);
        mapMutableMapOf.putAll(this.f);
        C1002310c54.LIZJ("poi_player_err", mapMutableMapOf);
        Iterator it = ((ArrayList) this.a).iterator();
        while (it.hasNext()) {
            ((InterfaceC20575915Wo) it.next()).onError(throwable);
        }
    }

    @Override // X.InterfaceC20575915Wo
    public final void LIZJ(PlayState state) {
        String strLIZIZ;
        String strLIZLLL;
        String str;
        Intrinsics.checkNotNullParameter(state, "state");
        Iterator it = ((ArrayList) this.a).iterator();
        while (it.hasNext()) {
            ((InterfaceC20575915Wo) it.next()).LIZJ(state);
        }
        if (state == PlayState.PLAY_STATE_PLAYING) {
            Pair[] pairArr = new Pair[5];
            C20577015Wz c20577015Wz = this.c;
            String str2 = "";
            if (c20577015Wz == null || (strLIZIZ = c20577015Wz.LIZIZ()) == null) {
                strLIZIZ = "";
            }
            pairArr[0] = TuplesKt.to("author_id", strLIZIZ);
            C20577015Wz c20577015Wz2 = this.c;
            if (c20577015Wz2 == null || (strLIZLLL = c20577015Wz2.LIZLLL()) == null) {
                strLIZLLL = "";
            }
            pairArr[1] = TuplesKt.to("group_id", strLIZLLL);
            if (this.g) {
                str = "pictures";
            } else {
                str = UGCMonitor.TYPE_VIDEO;
            }
            pairArr[2] = TuplesKt.to("content_type", str);
            pairArr[3] = TuplesKt.to("rank_index", String.valueOf(this.d + 1));
            pairArr[4] = TuplesKt.to("action_type", this.l.getType());
            Map mapMutableMapOf = MapsKt__MapsKt.mutableMapOf(pairArr);
            if (this.b == PoiMediaScene.SCENE_REC_FOOD.getScene()) {
                String str3 = this.e;
                if (str3 != null) {
                    str2 = str3;
                }
                mapMutableMapOf.put("content_name", str2);
            }
            mapMutableMapOf.putAll(this.f);
            C1002310c54.LIZJ("video_play", mapMutableMapOf);
        }
    }

    @Override // X.InterfaceC20575915Wo
    public final void onProgressUpdate(int i, int i2) {
        Iterator<InterfaceC20575915Wo> it = this.a.iterator();
        while (it.hasNext()) {
            it.next().onProgressUpdate(i, i2);
        }
    }

    @Override // X.InterfaceC20575915Wo
    public final void onVideoSizeChanged(int i, int i2) {
        if (this.g) {
            return;
        }
        Iterator<InterfaceC20575915Wo> it = this.a.iterator();
        while (it.hasNext()) {
            it.next().onVideoSizeChanged(i, i2);
        }
    }

    @Override // X.InterfaceC1898620zOj
    public final void onFailed(String urlStruct, Throwable th) {
        String message;
        Intrinsics.checkNotNullParameter(urlStruct, "urlStruct");
        ALog.e("PoiPlayer", "image loading onFailed", th);
        Pair[] pairArr = new Pair[4];
        String strLIZLLL = null;
        if (th != null) {
            message = th.getMessage();
        } else {
            message = null;
        }
        pairArr[0] = TuplesKt.to("error", message);
        pairArr[1] = TuplesKt.to(PushMessageHelper.ERROR_TYPE, "player");
        C20577015Wz c20577015Wz = this.c;
        if (c20577015Wz != null) {
            strLIZLLL = c20577015Wz.LIZLLL();
        }
        pairArr[2] = TuplesKt.to("curr_media_id", strLIZLLL);
        pairArr[3] = TuplesKt.to("poi_media_url", urlStruct);
        Map mapMutableMapOf = MapsKt__MapsKt.mutableMapOf(pairArr);
        mapMutableMapOf.putAll(this.f);
        C1002310c54.LIZJ("poi_player_err", mapMutableMapOf);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PoiPlayer(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        this.a = new ArrayList();
        this.b = -1;
        this.f = new LinkedHashMap();
        this.l = PoiPlayActionType.UNKNOWN;
        this.f11739m = LazyKt__LazyJVMKt.lazy(new ALambdaS834S0100000_3(context, 528));
        this.o = LazyKt__LazyJVMKt.lazy(AFLambdaS340S0000000_42.get$arr$(256));
        this.q = LazyKt__LazyJVMKt.lazy(new ALambdaS873S0100000_42(this, 479));
        this.r = LazyKt__LazyJVMKt.lazy(AFLambdaS340S0000000_42.get$arr$(257));
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, new int[]{R.attr.__res_0x7f0409d6, R.attr.__res_0x7f0409d7, R.attr.__res_0x7f0409d8});
        Intrinsics.checkNotNullExpressionValue(typedArrayObtainStyledAttributes, "obtainStyledAttributes(...)");
        Drawable drawable = typedArrayObtainStyledAttributes.getDrawable(2);
        this.i = drawable;
        if (drawable == null) {
            this.i = ContextCompat.getDrawable(context, R.drawable.__res_0x7f084d65);
        }
        this.j = typedArrayObtainStyledAttributes.getDrawable(0);
        this.k = typedArrayObtainStyledAttributes.getInt(1, 0);
        typedArrayObtainStyledAttributes.recycle();
        addView(getMControllerImg());
    }

    public final void LJIIIZ(int i, C15X9 c15x9, int i2, JsonObject jsonObject) {
        String strLIZ;
        boolean z;
        int size;
        List<String> data;
        final int i3;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt;
        ValueAnimator valueAnimatorOfFloat;
        ValueAnimator valueAnimatorOfFloat2;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt2;
        ValueAnimator valueAnimatorOfFloat3;
        ValueAnimator valueAnimatorOfFloat4;
        List<String> listLIZIZ;
        JsonObject jsonObjectLIZ;
        Object objCreateFailure;
        C20577015Wz c20577015WzLIZLLL = c15x9.LIZLLL();
        if (c20577015WzLIZLLL == null) {
            return;
        }
        C0G00 c0g00LIZIZ = c15x9.LIZIZ();
        if (c0g00LIZIZ != null && (jsonObjectLIZ = c0g00LIZIZ.LIZ()) != null) {
            try {
                this.e = new JsonParser().parse(jsonObjectLIZ.get("raw_data").getAsString()).getAsJsonObject().get(MiPushMessage.KEY_TITLE).getAsString();
                objCreateFailure = Unit.INSTANCE;
                Result.m1866constructorimpl(objCreateFailure);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.p.pl.poi66", "bid", "java/lang/Throwable", ProfileManager.VERSION);
                objCreateFailure = ResultKt.createFailure(th);
                Result.m1866constructorimpl(objCreateFailure);
            }
            Result.m1865boximpl(objCreateFailure);
        }
        this.b = i;
        this.c = c20577015WzLIZLLL;
        this.d = i2;
        ((LinkedHashMap) this.f).clear();
        C15X5 c15x5 = C15X5.LIZ;
        Map<String, String> map = this.f;
        AFLambdaS401S0000000_42 aFLambdaS401S0000000_42 = AFLambdaS401S0000000_42.get$arr$(94);
        c15x5.getClass();
        C15X5.LIZ(jsonObject, map, aFLambdaS401S0000000_42);
        JsonObject jsonObjectLJ = c15x9.LJ();
        if (jsonObjectLJ != null) {
            C15X5.LIZ(jsonObjectLJ, this.f, AFLambdaS401S0000000_42.get$arr$(95));
        }
        this.g = C15X5.LIZIZ(c20577015WzLIZLLL);
        C1919030zve c1919030zveLIZ = c20577015WzLIZLLL.LIZ();
        if (c1919030zveLIZ != null) {
            strLIZ = c1919030zveLIZ.LIZ();
        } else {
            strLIZ = null;
        }
        if (strLIZ != null && !StringsKt__StringsKt.isBlank(strLIZ)) {
            z = false;
        } else {
            z = true;
        }
        this.h = !z;
        if (this.g) {
            int i4 = 8;
            getMControllerImg().setVisibility(8);
            if (this.s == null) {
                SlidesPhotosView slidesPhotosView = new SlidesPhotosView(this, getMPhotosViewConfig(), new ALambdaS926S0100000_42(this, 427));
                C20576815Wx callback = getMPageChangeCallback();
                Intrinsics.checkNotNullParameter(callback, "callback");
                if (!slidesPhotosView.v.contains(callback)) {
                    slidesPhotosView.v.add(callback);
                }
                slidesPhotosView.u = getMSlidesProgressCallback();
                slidesPhotosView.c = this;
                slidesPhotosView.d = this;
                this.s = slidesPhotosView;
            }
            SlidesPhotosView slidesPhotosView2 = this.s;
            if (slidesPhotosView2 != null) {
                slidesPhotosView2.LIZ(1, new ViewGroup.LayoutParams(-1, -1));
            }
            SlidesPhotosView slidesPhotosView3 = this.s;
            if (slidesPhotosView3 != null) {
                SlidesPhotosView.LJFF(slidesPhotosView3);
                C1919030zve c1919030zveLIZ2 = c20577015WzLIZLLL.LIZ();
                if (c1919030zveLIZ2 != null && (listLIZIZ = c1919030zveLIZ2.LIZIZ()) != null) {
                    size = listLIZIZ.size();
                } else {
                    size = 0;
                }
                slidesPhotosView3.f = size;
                PoiSlidesPhotosProgressBar poiSlidesPhotosProgressBar = slidesPhotosView3.f11740m;
                if (slidesPhotosView3.e.getShowProgressBar() && slidesPhotosView3.f > 1) {
                    i4 = 0;
                }
                poiSlidesPhotosProgressBar.setVisibility(i4);
                if (slidesPhotosView3.e.getShowProgressBar() && (i3 = slidesPhotosView3.f) > 1) {
                    final PoiSlidesPhotosProgressBar poiSlidesPhotosProgressBar2 = slidesPhotosView3.f11740m;
                    int childCount = poiSlidesPhotosProgressBar2.getChildCount();
                    if (childCount != i3) {
                        if (childCount > 0 && !poiSlidesPhotosProgressBar2.e) {
                            if (childCount < i3) {
                                int childCount2 = poiSlidesPhotosProgressBar2.getChildCount();
                                if (i3 > childCount2 && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(poiSlidesPhotosProgressBar2, childCount2 - 1)) != null) {
                                    for (int i5 = childCount2; i5 < i3; i5++) {
                                        poiSlidesPhotosProgressBar2.addView(poiSlidesPhotosProgressBar2.LIZIZ(i5, i3));
                                    }
                                    poiSlidesPhotosProgressBar2.LIZ(i3);
                                    if (poiSlidesPhotosProgressBar2.getOrientation() == 0) {
                                        ViewGroup.LayoutParams layoutParams = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt2.getLayoutParams();
                                        Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type android.widget.LinearLayout.LayoutParams");
                                        LinearLayout.LayoutParams layoutParams2 = (LinearLayout.LayoutParams) layoutParams;
                                        int i6 = (int) poiSlidesPhotosProgressBar2.c;
                                        layoutParams2.rightMargin = i6;
                                        layoutParams2.setMarginEnd(i6);
                                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt2, layoutParams2);
                                        float measuredWidth = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt2.getMeasuredWidth();
                                        float f = poiSlidesPhotosProgressBar2.f;
                                        valueAnimatorOfFloat3 = ObjectAnimator.ofFloat(measuredWidth, f);
                                        Intrinsics.checkNotNullExpressionValue(valueAnimatorOfFloat3, "ofFloat(...)");
                                        valueAnimatorOfFloat3.addUpdateListener(new AUListenerS20S0101000_1(childCount2, poiSlidesPhotosProgressBar2, 19));
                                        valueAnimatorOfFloat4 = ObjectAnimator.ofFloat(0.0f, f);
                                        Intrinsics.checkNotNullExpressionValue(valueAnimatorOfFloat4, "ofFloat(...)");
                                        valueAnimatorOfFloat4.addUpdateListener(new AUListenerS1S0102000_1(childCount2, i3, (Object) poiSlidesPhotosProgressBar2, 15));
                                    } else {
                                        ViewGroup.LayoutParams layoutParams3 = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt2.getLayoutParams();
                                        Intrinsics.checkNotNull(layoutParams3, "null cannot be cast to non-null type android.widget.LinearLayout.LayoutParams");
                                        LinearLayout.LayoutParams layoutParams4 = (LinearLayout.LayoutParams) layoutParams3;
                                        layoutParams4.bottomMargin = (int) poiSlidesPhotosProgressBar2.c;
                                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt2, layoutParams4);
                                        float measuredHeight = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt2.getMeasuredHeight();
                                        float f2 = poiSlidesPhotosProgressBar2.g;
                                        valueAnimatorOfFloat3 = ObjectAnimator.ofFloat(measuredHeight, f2);
                                        Intrinsics.checkNotNullExpressionValue(valueAnimatorOfFloat3, "ofFloat(...)");
                                        valueAnimatorOfFloat3.addUpdateListener(new AUListenerS20S0101000_1(childCount2, poiSlidesPhotosProgressBar2, 20));
                                        valueAnimatorOfFloat4 = ObjectAnimator.ofFloat(0.0f, f2);
                                        Intrinsics.checkNotNullExpressionValue(valueAnimatorOfFloat4, "ofFloat(...)");
                                        valueAnimatorOfFloat4.addUpdateListener(new AUListenerS1S0102000_1(childCount2, i3, (Object) poiSlidesPhotosProgressBar2, 16));
                                    }
                                    AnimatorSet animatorSet = new AnimatorSet();
                                    animatorSet.play(valueAnimatorOfFloat3).with(valueAnimatorOfFloat4);
                                    animatorSet.start();
                                }
                            } else {
                                final int childCount3 = poiSlidesPhotosProgressBar2.getChildCount();
                                if (i3 < childCount3 && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(poiSlidesPhotosProgressBar2, i3 - 1)) != null) {
                                    poiSlidesPhotosProgressBar2.LIZ(i3);
                                    if (poiSlidesPhotosProgressBar2.getOrientation() == 0) {
                                        ViewGroup.LayoutParams layoutParams5 = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt.getLayoutParams();
                                        Intrinsics.checkNotNull(layoutParams5, "null cannot be cast to non-null type android.widget.LinearLayout.LayoutParams");
                                        LinearLayout.LayoutParams layoutParams6 = (LinearLayout.LayoutParams) layoutParams5;
                                        layoutParams6.rightMargin = 0;
                                        layoutParams6.setMarginEnd(0);
                                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt, layoutParams6);
                                        float measuredWidth2 = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt.getMeasuredWidth();
                                        valueAnimatorOfFloat = ObjectAnimator.ofFloat(measuredWidth2, poiSlidesPhotosProgressBar2.f);
                                        Intrinsics.checkNotNullExpressionValue(valueAnimatorOfFloat, "ofFloat(...)");
                                        valueAnimatorOfFloat.addUpdateListener(new AUListenerS20S0101000_1(i3, poiSlidesPhotosProgressBar2, 21));
                                        valueAnimatorOfFloat2 = ObjectAnimator.ofFloat(measuredWidth2, 0.0f);
                                        Intrinsics.checkNotNullExpressionValue(valueAnimatorOfFloat2, "ofFloat(...)");
                                        valueAnimatorOfFloat2.addUpdateListener(new AUListenerS1S0102000_1(i3, childCount3, (Object) poiSlidesPhotosProgressBar2, 17));
                                    } else {
                                        ViewGroup.LayoutParams layoutParams7 = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt.getLayoutParams();
                                        Intrinsics.checkNotNull(layoutParams7, "null cannot be cast to non-null type android.widget.LinearLayout.LayoutParams");
                                        LinearLayout.LayoutParams layoutParams8 = (LinearLayout.LayoutParams) layoutParams7;
                                        layoutParams8.bottomMargin = 0;
                                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt, layoutParams8);
                                        float measuredHeight2 = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt.getMeasuredHeight();
                                        float f3 = poiSlidesPhotosProgressBar2.g;
                                        valueAnimatorOfFloat = ObjectAnimator.ofFloat(measuredHeight2, f3);
                                        Intrinsics.checkNotNullExpressionValue(valueAnimatorOfFloat, "ofFloat(...)");
                                        valueAnimatorOfFloat.addUpdateListener(new AUListenerS20S0101000_1(i3, poiSlidesPhotosProgressBar2, 22));
                                        valueAnimatorOfFloat2 = ObjectAnimator.ofFloat(f3, 0.0f);
                                        Intrinsics.checkNotNullExpressionValue(valueAnimatorOfFloat2, "ofFloat(...)");
                                        valueAnimatorOfFloat2.addUpdateListener(new AUListenerS1S0102000_1(i3, childCount3, (Object) poiSlidesPhotosProgressBar2, 18));
                                    }
                                    AnimatorSet animatorSet2 = new AnimatorSet();
                                    animatorSet2.play(valueAnimatorOfFloat2).with(valueAnimatorOfFloat);
                                    TimonTransmit.android_animation_Animator_addListener(animatorSet2, new Animator.AnimatorListener() { // from class: X.03jj
                                        public DelegateAnimatorListener _d_p;

                                        @Override // android.animation.Animator.AnimatorListener
                                        public final void onAnimationRepeat(Animator animation) {
                                            Intrinsics.checkNotNullParameter(animation, "animation");
                                        }

                                        @Override // android.animation.Animator.AnimatorListener
                                        public final void onAnimationStart(Animator animation) {
                                            Intrinsics.checkNotNullParameter(animation, "animation");
                                        }

                                        @Override // android.animation.Animator.AnimatorListener
                                        public final void onAnimationCancel(Animator animation) {
                                            Intrinsics.checkNotNullParameter(animation, "animation");
                                            int i7 = childCount3 - 1;
                                            if (i3 > i7) {
                                                return;
                                            }
                                            while (true) {
                                                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(poiSlidesPhotosProgressBar2, i7);
                                                if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt3 != null) {
                                                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(poiSlidesPhotosProgressBar2, viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt3);
                                                }
                                                if (i7 != i3) {
                                                    i7--;
                                                } else {
                                                    return;
                                                }
                                            }
                                        }

                                        @Override // android.animation.Animator.AnimatorListener
                                        public final void onAnimationEnd(Animator animation) {
                                            Intrinsics.checkNotNullParameter(animation, "animation");
                                            int i7 = childCount3 - 1;
                                            if (i3 > i7) {
                                                return;
                                            }
                                            while (true) {
                                                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(poiSlidesPhotosProgressBar2, i7);
                                                if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt3 != null) {
                                                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(poiSlidesPhotosProgressBar2, viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt3);
                                                }
                                                if (i7 != i3) {
                                                    i7--;
                                                } else {
                                                    return;
                                                }
                                            }
                                        }
                                    });
                                    animatorSet2.start();
                                }
                            }
                        } else {
                            poiSlidesPhotosProgressBar2.a = 0;
                            poiSlidesPhotosProgressBar2.f = 0;
                            poiSlidesPhotosProgressBar2.g = 0;
                            poiSlidesPhotosProgressBar2.c = poiSlidesPhotosProgressBar2.b;
                            poiSlidesPhotosProgressBar2.LIZJ(0);
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(poiSlidesPhotosProgressBar2);
                            poiSlidesPhotosProgressBar2.LIZ(i3);
                            int i7 = 0;
                            do {
                                poiSlidesPhotosProgressBar2.addView(poiSlidesPhotosProgressBar2.LIZIZ(i7, i3));
                                i7++;
                            } while (i7 < i3);
                        }
                    }
                    PoiSlidesPhotosProgressBar poiSlidesPhotosProgressBar3 = slidesPhotosView3.f11740m;
                    int childCount4 = poiSlidesPhotosProgressBar3.getChildCount();
                    int i8 = 0;
                    while (i8 < childCount4) {
                        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(poiSlidesPhotosProgressBar3, i8);
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("图片");
                        i8++;
                        sb.append(i8);
                        sb.append("，按钮");
                        viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt3.setContentDescription(StringBuilderCache.release(sb));
                    }
                }
                C1898590zOg c1898590zOg = slidesPhotosView3.l;
                C1919030zve c1919030zveLIZ3 = c20577015WzLIZLLL.LIZ();
                if (c1919030zveLIZ3 == null || (data = c1919030zveLIZ3.LIZIZ()) == null) {
                    data = CollectionsKt__CollectionsKt.emptyList();
                }
                c1898590zOg.getClass();
                Intrinsics.checkNotNullParameter(data, "data");
                ((ArrayList) c1898590zOg.a).clear();
                ((ArrayList) c1898590zOg.a).addAll(data);
                c1898590zOg.notifyDataSetChanged();
            }
            if (this.h) {
                LJIIJ(c20577015WzLIZLLL);
                return;
            }
            PoiVideoView poiVideoView = this.n;
            if (poiVideoView != null && poiVideoView.a.indexOfChild(poiVideoView.LJ()) != -1) {
                poiVideoView.LJ().pause();
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(poiVideoView.a, poiVideoView.LJ());
            }
            this.n = null;
            return;
        }
        SlidesPhotosView slidesPhotosView4 = this.s;
        if (slidesPhotosView4 != null && slidesPhotosView4.a.indexOfChild(slidesPhotosView4.h) != -1) {
            slidesPhotosView4.LJII();
            PoiSlidesPhotosProgressBar poiSlidesPhotosProgressBar4 = slidesPhotosView4.f11740m;
            poiSlidesPhotosProgressBar4.a = 0;
            poiSlidesPhotosProgressBar4.f = 0;
            poiSlidesPhotosProgressBar4.g = 0;
            poiSlidesPhotosProgressBar4.c = poiSlidesPhotosProgressBar4.b;
            poiSlidesPhotosProgressBar4.LIZJ(0);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(poiSlidesPhotosProgressBar4);
            slidesPhotosView4.v.clear();
            slidesPhotosView4.w.clear();
            slidesPhotosView4.q = false;
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(slidesPhotosView4.a, slidesPhotosView4.h);
        }
        this.s = null;
        LJIIJ(c20577015WzLIZLLL);
    }
}
