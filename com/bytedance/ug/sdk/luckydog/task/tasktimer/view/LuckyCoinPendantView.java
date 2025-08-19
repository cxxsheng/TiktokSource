package com.bytedance.ug.sdk.luckydog.task.tasktimer.view;

import X.AbstractC20490614zt;
import X.AnonymousClass1502;
import X.AnonymousClass1503;
import X.C0AQV;
import X.C0XNL;
import X.C154P;
import X.C20486614zF;
import X.C20490914zw;
import X.C20491114zy;
import X.InterpolatorC2369251Hi4;
import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.graphics.PointF;
import android.os.Message;
import android.text.TextUtils;
import android.view.MotionEvent;
import android.view.View;
import android.view.animation.Interpolator;
import android.view.animation.LinearInterpolator;
import android.widget.ImageView;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.airbnb.lottie.LottieAnimationView;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.collection.WeakHandler;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.scene.Scene;
import com.bytedance.ug.sdk.luckydog.api.log.LuckyDogLogger;
import com.bytedance.ug.sdk.luckydog.api.manager.LuckyDogApiConfigManager;
import com.bytedance.ug.sdk.luckydog.api.model.ActionTaskModel;
import com.bytedance.ug.sdk.luckydog.api.network.NetworkWrapper;
import com.bytedance.ug.sdk.luckydog.task.pendant.UIExtKt;
import com.bytedance.ug.sdk.luckydog.task.tasktimer.view.LuckyCoinPendantView;
import com.google.gson.Gson;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import defpackage.v2;
import java.util.HashMap;
import java.util.LinkedHashMap;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS152S0110000_41;
import kotlin.jvm.internal.ALambdaS872S0100000_41;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import t.TimonTransmit;

/* loaded from: classes37.dex */
public final class LuckyCoinPendantView extends AbstractC20490614zt implements WeakHandler.IHandler {

    /* renamed from: m, reason: collision with root package name */
    public static final /* synthetic */ int f8136m = 0;
    public TimerTaskRepeatPendantState b;
    public final WeakHandler c;
    public AnonymousClass1503 d;
    public int e;
    public int f;
    public int g;
    public final C20486614zF h;
    public ActionTaskModel i;
    public volatile boolean j;
    public volatile boolean k;
    public HashMap l;

    public final View LIZIZ(int i) {
        if (this.l == null) {
            this.l = new HashMap();
        }
        View view = (View) this.l.get(Integer.valueOf(i));
        if (view != null) {
            return view;
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, i);
        this.l.put(Integer.valueOf(i), viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
    }

    public final String getTaskID() {
        ActionTaskModel actionTaskModel = this.i;
        if (actionTaskModel != null) {
            return actionTaskModel.getTaskId();
        }
        return null;
    }

    private final String getGroup() {
        JSONObject jSONObject;
        ActionTaskModel actionTaskModel = this.i;
        if (actionTaskModel != null && (jSONObject = actionTaskModel.LJII) != null) {
            return jSONObject.optString("luckydog_activity_id");
        }
        return null;
    }

    private final String getScenes() {
        JSONObject jSONObject;
        ActionTaskModel actionTaskModel = this.i;
        if (actionTaskModel != null && (jSONObject = actionTaskModel.LJII) != null) {
            return jSONObject.optString("scenes");
        }
        return null;
    }

    public final String getSceneId() {
        JSONObject jSONObject;
        ActionTaskModel actionTaskModel = this.i;
        if (actionTaskModel != null && (jSONObject = actionTaskModel.LJII) != null) {
            return jSONObject.optString("scene_id");
        }
        return null;
    }

    public final String getEventTaskStatus() {
        int i = C20490914zw.LIZIZ[this.b.ordinal()];
        if (i != 1) {
            if (i != 2) {
                if (i != 3) {
                    if (i == 4) {
                        return "0";
                    }
                    throw new NoWhenBranchMatchedException();
                }
                return ProfileManager.VERSION;
            }
            return "2";
        }
        return "3";
    }

    public final void LIZJ() {
        String strOptString;
        String strOptString2;
        JSONObject jSONObject;
        JSONObject jSONObject2;
        JSONObject jSONObject3;
        int i = C20490914zw.LIZ[this.b.ordinal()];
        if (i != 1) {
            if (i == 2) {
                String string = getContext().getString(R.string.__res_0x7f115602);
                Intrinsics.checkExpressionValueIsNotNull(string, "context.getString(R.stri…pendant_bubble_task_done)");
                LJ(string);
            }
        } else {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("浏览");
            sb.append(this.e - this.g);
            sb.append("秒领");
            sb.append(this.f);
            sb.append("金币");
            LJ(StringBuilderCache.release(sb));
        }
        AnonymousClass1502 anonymousClass1502 = AnonymousClass1502.LIZ;
        ActionTaskModel actionTaskModel = this.i;
        String strOptString3 = null;
        if (actionTaskModel != null && (jSONObject3 = actionTaskModel.LJII) != null) {
            strOptString = jSONObject3.optString("luckydog_activity_id");
        } else {
            strOptString = null;
        }
        ActionTaskModel actionTaskModel2 = this.i;
        if (actionTaskModel2 != null && (jSONObject2 = actionTaskModel2.LJII) != null) {
            strOptString2 = jSONObject2.optString("enter_from");
        } else {
            strOptString2 = null;
        }
        String taskID = getTaskID();
        ActionTaskModel actionTaskModel3 = this.i;
        if (actionTaskModel3 != null && (jSONObject = actionTaskModel3.LJII) != null) {
            strOptString3 = jSONObject.optString("task_name");
        }
        anonymousClass1502.onTimerPendantClickEvent(strOptString, strOptString2, taskID, strOptString3, "time_icon", getEventTaskStatus());
    }

    public final void LJII() {
        int i = C20490914zw.LIZJ[this.b.ordinal()];
        if (i != 1) {
            if (i != 2) {
                if (i == 3) {
                    ImageView lucky_coin_pendant_content_iv = (ImageView) LIZIZ(R.id.p_a_res_0x7f0a6bc5);
                    Intrinsics.checkExpressionValueIsNotNull(lucky_coin_pendant_content_iv, "lucky_coin_pendant_content_iv");
                    lucky_coin_pendant_content_iv.setVisibility(8);
                    ImageView lucky_coin_pendant_content_lottie = (ImageView) LIZIZ(R.id.p_b_res_0x7f0a6bc6);
                    Intrinsics.checkExpressionValueIsNotNull(lucky_coin_pendant_content_lottie, "lucky_coin_pendant_content_lottie");
                    lucky_coin_pendant_content_lottie.setVisibility(0);
                    return;
                }
                return;
            }
            ImageView lucky_coin_pendant_content_iv2 = (ImageView) LIZIZ(R.id.p_a_res_0x7f0a6bc5);
            Intrinsics.checkExpressionValueIsNotNull(lucky_coin_pendant_content_iv2, "lucky_coin_pendant_content_iv");
            lucky_coin_pendant_content_iv2.setVisibility(8);
            ImageView lucky_coin_pendant_content_lottie2 = (ImageView) LIZIZ(R.id.p_b_res_0x7f0a6bc6);
            Intrinsics.checkExpressionValueIsNotNull(lucky_coin_pendant_content_lottie2, "lucky_coin_pendant_content_lottie");
            lucky_coin_pendant_content_lottie2.setVisibility(0);
            ((LottieAnimationView) LIZIZ(R.id.p_b_res_0x7f0a6bc6)).addAnimatorListener(new Animator.AnimatorListener() { // from class: X.14zz
                public DelegateAnimatorListener _d_p;

                @Override // android.animation.Animator.AnimatorListener
                public final void onAnimationCancel(Animator animator) {
                }

                @Override // android.animation.Animator.AnimatorListener
                public final void onAnimationRepeat(Animator animator) {
                }

                @Override // android.animation.Animator.AnimatorListener
                public final void onAnimationStart(Animator animator) {
                    this.a.k = false;
                }

                @Override // android.animation.Animator.AnimatorListener
                public final void onAnimationEnd(Animator animator) throws JSONException {
                    LuckyCoinPendantView luckyCoinPendantView;
                    AnonymousClass1503 anonymousClass1503;
                    if (this.a.j && (anonymousClass1503 = (luckyCoinPendantView = this.a).d) != null) {
                        luckyCoinPendantView.LJFF(anonymousClass1503);
                    }
                    this.a.k = true;
                    ((LottieAnimationView) this.a.LIZIZ(R.id.p_b_res_0x7f0a6bc6)).removeAnimatorListener(this);
                }
            });
            ((LottieAnimationView) LIZIZ(R.id.p_b_res_0x7f0a6bc6)).playAnimation();
            return;
        }
        ImageView lucky_coin_pendant_content_iv3 = (ImageView) LIZIZ(R.id.p_a_res_0x7f0a6bc5);
        Intrinsics.checkExpressionValueIsNotNull(lucky_coin_pendant_content_iv3, "lucky_coin_pendant_content_iv");
        lucky_coin_pendant_content_iv3.setVisibility(0);
        ImageView lucky_coin_pendant_content_lottie3 = (ImageView) LIZIZ(R.id.p_b_res_0x7f0a6bc6);
        Intrinsics.checkExpressionValueIsNotNull(lucky_coin_pendant_content_lottie3, "lucky_coin_pendant_content_lottie");
        lucky_coin_pendant_content_lottie3.setVisibility(8);
    }

    public final void LJIIIIZZ(TimerTaskPendantState timerTaskPendantState) {
        TimerTaskRepeatPendantState timerTaskRepeatPendantState;
        int i = C20490914zw.LJ[timerTaskPendantState.ordinal()];
        if (i != 1) {
            if (i != 2 && i != 3) {
                if (i == 4) {
                    timerTaskRepeatPendantState = TimerTaskRepeatPendantState.REWARD;
                } else {
                    throw new NoWhenBranchMatchedException();
                }
            } else {
                timerTaskRepeatPendantState = TimerTaskRepeatPendantState.COUNT_DOWN;
            }
        } else {
            timerTaskRepeatPendantState = TimerTaskRepeatPendantState.NOT_START;
        }
        this.b = timerTaskRepeatPendantState;
    }

    @Override // com.bytedance.common.utility.collection.WeakHandler.IHandler
    public final void handleMsg(Message message) {
        Integer numValueOf;
        if (message != null && (numValueOf = Integer.valueOf(message.what)) != null && numValueOf.intValue() == 0) {
            View top_bubble_tv = LIZIZ(R.id._0xc_res_0x7f0aaf26);
            Intrinsics.checkExpressionValueIsNotNull(top_bubble_tv, "top_bubble_tv");
            top_bubble_tv.setVisibility(4);
        }
    }

    @Override // X.AbstractC20490614zt, android.view.View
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
                CatcherTrace.reportThrowable(e, "c.b.ug.sd.luc.ta.tasktimer.v.LuckyCoinPendantView", "com_bytedance_ug_sdk_luckydog_task_tasktimer_view_LuckyCoinPendantView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public final void LJ(String str) {
        long jLongValue;
        Long lValueOf;
        TextView top_bubble_tv = (TextView) LIZIZ(R.id._0xc_res_0x7f0aaf26);
        Intrinsics.checkExpressionValueIsNotNull(top_bubble_tv, "top_bubble_tv");
        top_bubble_tv.setText(str);
        View top_bubble_tv2 = LIZIZ(R.id._0xc_res_0x7f0aaf26);
        Intrinsics.checkExpressionValueIsNotNull(top_bubble_tv2, "top_bubble_tv");
        top_bubble_tv2.setVisibility(0);
        QmiHandler.removeMessages2(this.c, 0);
        C0AQV c0aqvLJIILIIL = this.h.LJIILIIL();
        if (c0aqvLJIILIIL != null && (lValueOf = Long.valueOf((long) c0aqvLJIILIIL.LJFF())) != null && lValueOf.longValue() > 0) {
            jLongValue = lValueOf.longValue();
        } else {
            jLongValue = 2;
        }
        this.c.sendEmptyMessageDelayed(0, jLongValue * 1000);
    }

    public final void LJIIIZ(boolean z) {
        if (this.h.LJIIIIZZ()) {
            int i = C20490914zw.LIZLLL[this.b.ordinal()];
            int i2 = 2;
            if (i != 1) {
                if (i != 2) {
                    if (i == 3) {
                        ImageView lucky_coin_pendant_content_lottie = (ImageView) LIZIZ(R.id.p_b_res_0x7f0a6bc6);
                        Intrinsics.checkExpressionValueIsNotNull(lucky_coin_pendant_content_lottie, "lucky_coin_pendant_content_lottie");
                        lucky_coin_pendant_content_lottie.setVisibility(8);
                        ImageView lucky_coin_pendant_content_iv = (ImageView) LIZIZ(R.id.p_a_res_0x7f0a6bc5);
                        Intrinsics.checkExpressionValueIsNotNull(lucky_coin_pendant_content_iv, "lucky_coin_pendant_content_iv");
                        lucky_coin_pendant_content_iv.setVisibility(0);
                        TextView bottom_capsule_coin_tv = (TextView) LIZIZ(R.id.b5__res_0x7f0a1203);
                        Intrinsics.checkExpressionValueIsNotNull(bottom_capsule_coin_tv, "bottom_capsule_coin_tv");
                        Context context = getContext();
                        Intrinsics.checkExpressionValueIsNotNull(context, "context");
                        bottom_capsule_coin_tv.setText(context.getResources().getText(R.string.__res_0x7f11560c));
                        View bottom_capsule_fl = LIZIZ(R.id.b6a);
                        Intrinsics.checkExpressionValueIsNotNull(bottom_capsule_fl, "bottom_capsule_fl");
                        bottom_capsule_fl.setBackground(getContext().getDrawable(R.drawable.__res_0x7f084486));
                        return;
                    }
                    return;
                }
                LIZLLL(this.f, this.e - this.g, 1);
                this.j = false;
                final String group = getGroup();
                final String str = "";
                if (group == null) {
                    group = "";
                }
                String sceneId = getSceneId();
                if (sceneId != null) {
                    str = sceneId;
                }
                final JSONArray jSONArray = new JSONArray();
                jSONArray.put(getTaskID());
                final LuckyCoinPendantView$requestNextTaskInfo$2 luckyCoinPendantView$requestNextTaskInfo$2 = new LuckyCoinPendantView$requestNextTaskInfo$2(this);
                StringBuilder sb = StringBuilderCache.get();
                sb.append("requestTaskViewInfo start, group=");
                sb.append(group);
                sb.append(", scene=");
                sb.append(str);
                sb.append(", taskIds=");
                sb.append(jSONArray);
                LuckyDogLogger.i("LuckyTaskTimerReqManager", StringBuilderCache.release(sb));
                LuckyDogApiConfigManager.INSTANCE.execute(new Runnable() { // from class: X.14wg
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() throws JSONException {
                        String strOptString;
                        int iOptInt;
                        String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString;
                        try {
                            LinkedHashMap linkedHashMap = new LinkedHashMap();
                            linkedHashMap.put("group", group);
                            JSONObject jSONObject = new JSONObject();
                            jSONObject.put(Scene.SCENE_SERVICE, str);
                            jSONObject.put("task_ids", jSONArray);
                            String str2 = (String) NetworkWrapper.LIZJ("https://polaris.zijieapi.com/polaris/task/mget_task_view", linkedHashMap, jSONObject).body();
                            iOptInt = -1;
                            if (!TextUtils.isEmpty(str2)) {
                                JSONObject jSONObject2 = new JSONObject(str2);
                                iOptInt = jSONObject2.optInt("status_code", -1);
                                String str3 = "";
                                if (iOptInt == 0) {
                                    JSONObject jSONObjectOptJSONObject = jSONObject2.optJSONObject("data");
                                    Gson gson = new Gson();
                                    if (jSONObjectOptJSONObject != null && (strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObjectOptJSONObject)) != null) {
                                        str3 = strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString;
                                    }
                                    C01JX taskViewModel = (C01JX) gson.fromJson(str3, C01JX.class);
                                    InterfaceC20470814wh interfaceC20470814wh = luckyCoinPendantView$requestNextTaskInfo$2;
                                    Intrinsics.checkExpressionValueIsNotNull(taskViewModel, "taskViewModel");
                                    interfaceC20470814wh.LIZ(taskViewModel);
                                    return;
                                }
                                strOptString = jSONObject2.optString("msg", "");
                                Intrinsics.checkExpressionValueIsNotNull(strOptString, "res.optString(\"msg\", \"\")");
                            } else {
                                strOptString = "response is empty";
                            }
                        } catch (Exception e) {
                            CatcherTrace.reportThrowable(e, "c.b.ug.sd.luc.ta.tasktimer.LuckyTaskTimerReqManager$requestTaskViewInfo$1", "ru", "java/lang/Exception", ProfileManager.VERSION);
                            strOptString = "throw " + e.getMessage();
                            iOptInt = -2;
                        }
                        LuckyDogLogger.i("LuckyTaskTimerReqManager", "uploadTime callback errCode = " + iOptInt + ", errMsg = " + strOptString);
                        luckyCoinPendantView$requestNextTaskInfo$2.onFail(iOptInt, strOptString);
                    }
                });
                return;
            }
            int i3 = this.e - this.g;
            int i4 = this.f;
            if (!z) {
                i2 = 0;
            }
            LIZLLL(i4, i3, i2);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:102:0x019d A[PHI: r4 r6 r7 r8
      0x019d: PHI (r4v5 int) = (r4v4 int), (r4v8 int), (r4v8 int) binds: [B:100:0x019a, B:81:0x0151, B:83:0x0155] A[DONT_GENERATE, DONT_INLINE]
      0x019d: PHI (r6v6 java.lang.String) = (r6v5 java.lang.String), (r6v8 java.lang.String), (r6v8 java.lang.String) binds: [B:100:0x019a, B:81:0x0151, B:83:0x0155] A[DONT_GENERATE, DONT_INLINE]
      0x019d: PHI (r7v3 java.lang.String) = (r7v2 java.lang.String), (r7v5 java.lang.String), (r7v5 java.lang.String) binds: [B:100:0x019a, B:81:0x0151, B:83:0x0155] A[DONT_GENERATE, DONT_INLINE]
      0x019d: PHI (r8v2 int) = (r8v1 int), (r8v4 int), (r8v4 int) binds: [B:100:0x019a, B:81:0x0151, B:83:0x0155] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:64:0x011b A[PHI: r6
      0x011b: PHI (r6v11 java.lang.String) = (r6v2 java.lang.String), (r6v12 java.lang.String) binds: [B:91:0x018e, B:63:0x0119] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:70:0x012d A[PHI: r6 r7
      0x012d: PHI (r6v10 java.lang.String) = (r6v3 java.lang.String), (r6v11 java.lang.String) binds: [B:94:0x0192, B:69:0x012b] A[DONT_GENERATE, DONT_INLINE]
      0x012d: PHI (r7v7 java.lang.String) = (r7v0 java.lang.String), (r7v8 java.lang.String) binds: [B:94:0x0192, B:69:0x012b] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:93:0x0191 A[PHI: r6
      0x0191: PHI (r6v3 java.lang.String) = (r6v2 java.lang.String), (r6v11 java.lang.String), (r6v11 java.lang.String), (r6v11 java.lang.String) binds: [B:91:0x018e, B:65:0x011f, B:67:0x0123, B:69:0x012b] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:96:0x0195 A[PHI: r6 r7
      0x0195: PHI (r6v4 java.lang.String) = (r6v3 java.lang.String), (r6v10 java.lang.String), (r6v10 java.lang.String) binds: [B:94:0x0192, B:71:0x0131, B:73:0x0135] A[DONT_GENERATE, DONT_INLINE]
      0x0195: PHI (r7v1 java.lang.String) = (r7v0 java.lang.String), (r7v7 java.lang.String), (r7v7 java.lang.String) binds: [B:94:0x0192, B:71:0x0131, B:73:0x0135] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:99:0x0199 A[PHI: r4 r6 r7
      0x0199: PHI (r4v4 int) = (r4v3 int), (r4v9 int), (r4v9 int) binds: [B:97:0x0196, B:76:0x0141, B:78:0x0145] A[DONT_GENERATE, DONT_INLINE]
      0x0199: PHI (r6v5 java.lang.String) = (r6v4 java.lang.String), (r6v9 java.lang.String), (r6v9 java.lang.String) binds: [B:97:0x0196, B:76:0x0141, B:78:0x0145] A[DONT_GENERATE, DONT_INLINE]
      0x0199: PHI (r7v2 java.lang.String) = (r7v1 java.lang.String), (r7v6 java.lang.String), (r7v6 java.lang.String) binds: [B:97:0x0196, B:76:0x0141, B:78:0x0145] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJFF(X.AnonymousClass1503 r25) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 418
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.ug.sdk.luckydog.task.tasktimer.view.LuckyCoinPendantView.LJFF(X.1503):void");
    }

    public LuckyCoinPendantView(Context context, C20491114zy c20491114zy) {
        super(context);
        this.b = TimerTaskRepeatPendantState.COUNT_DOWN;
        WeakHandler weakHandler = new WeakHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper(), this);
        QmiHandler.setName2(weakHandler, "LuckyCoinPendantView_<init>_mHandler");
        this.c = weakHandler;
        LJIIIIZZ(c20491114zy.LIZLLL);
        this.h = c20491114zy.LJ;
        this.e = c20491114zy.LIZ;
        this.g = c20491114zy.LIZIZ;
        this.f = c20491114zy.LIZJ;
        this.i = c20491114zy.LJII;
        UIExtKt.ensureMainThread(new ALambdaS872S0100000_41(this, 134));
    }

    public final void LIZLLL(int i, int i2, int i3) {
        TextView bottom_capsule_coin_tv = (TextView) LIZIZ(R.id.b5__res_0x7f0a1203);
        Intrinsics.checkExpressionValueIsNotNull(bottom_capsule_coin_tv, "bottom_capsule_coin_tv");
        StringBuilder sb = StringBuilderCache.get();
        sb.append('+');
        sb.append(i);
        bottom_capsule_coin_tv.setText(StringBuilderCache.release(sb));
        if (i2 > 60) {
            int i4 = i2 % 60;
            int i5 = i2 / 60;
            String strValueOf = String.valueOf(i4);
            if (i4 < 10) {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append('0');
                sb2.append(strValueOf);
                strValueOf = StringBuilderCache.release(sb2);
            }
            TextView bottom_capsule_time_tv = (TextView) LIZIZ(R.id.b6b);
            Intrinsics.checkExpressionValueIsNotNull(bottom_capsule_time_tv, "bottom_capsule_time_tv");
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append(i5);
            sb3.append(':');
            sb3.append(strValueOf);
            bottom_capsule_time_tv.setText(StringBuilderCache.release(sb3));
        } else {
            TextView bottom_capsule_time_tv2 = (TextView) LIZIZ(R.id.b6b);
            Intrinsics.checkExpressionValueIsNotNull(bottom_capsule_time_tv2, "bottom_capsule_time_tv");
            StringBuilder sb4 = StringBuilderCache.get();
            sb4.append(i2);
            sb4.append((char) 31186);
            bottom_capsule_time_tv2.setText(StringBuilderCache.release(sb4));
        }
        if (i3 == 1) {
            View bottom_capsule_coin_tv2 = LIZIZ(R.id.b5__res_0x7f0a1203);
            Intrinsics.checkExpressionValueIsNotNull(bottom_capsule_coin_tv2, "bottom_capsule_coin_tv");
            View bottom_capsule_time_tv3 = LIZIZ(R.id.b6b);
            Intrinsics.checkExpressionValueIsNotNull(bottom_capsule_time_tv3, "bottom_capsule_time_tv");
            LJI(bottom_capsule_coin_tv2, bottom_capsule_time_tv3, 300L, new LinearInterpolator(), new InterpolatorC2369251Hi4() { // from class: X.1Hi7
                {
                    PointF pointF = this.LIZIZ;
                    pointF.x = 0.17f;
                    pointF.y = 0.0f;
                    PointF pointF2 = this.LIZJ;
                    pointF2.x = 0.83f;
                    pointF2.y = 1.0f;
                }
            }, 0.0f, 1.1f, 1.0f);
            return;
        }
        if (i3 != 2) {
            return;
        }
        View bottom_capsule_time_tv4 = LIZIZ(R.id.b6b);
        Intrinsics.checkExpressionValueIsNotNull(bottom_capsule_time_tv4, "bottom_capsule_time_tv");
        View bottom_capsule_coin_tv3 = LIZIZ(R.id.b5__res_0x7f0a1203);
        Intrinsics.checkExpressionValueIsNotNull(bottom_capsule_coin_tv3, "bottom_capsule_coin_tv");
        LJI(bottom_capsule_time_tv4, bottom_capsule_coin_tv3, 100L, new InterpolatorC2369251Hi4() { // from class: X.1Hi7
            {
                PointF pointF = this.LIZIZ;
                pointF.x = 0.17f;
                pointF.y = 0.0f;
                PointF pointF2 = this.LIZJ;
                pointF2.x = 0.83f;
                pointF2.y = 1.0f;
            }
        }, new LinearInterpolator(), 0.0f, 1.0f);
    }

    @Override // X.AbstractC20490614zt
    public final void LIZ(TimerTaskPendantState timerTaskPendantState, int i, Function0<Unit> function0, Function0<Unit> function02) {
        TimerTaskRepeatPendantState timerTaskRepeatPendantState;
        if (this.b != TimerTaskRepeatPendantState.FINISHED) {
            int i2 = C20490914zw.LJFF[timerTaskPendantState.ordinal()];
            boolean z = true;
            if (i2 != 1) {
                if (i2 != 2 && i2 != 3) {
                    if (i2 == 4) {
                        timerTaskRepeatPendantState = TimerTaskRepeatPendantState.REWARD;
                    } else {
                        throw new NoWhenBranchMatchedException();
                    }
                } else {
                    timerTaskRepeatPendantState = TimerTaskRepeatPendantState.COUNT_DOWN;
                }
            } else {
                timerTaskRepeatPendantState = TimerTaskRepeatPendantState.NOT_START;
            }
            TimerTaskRepeatPendantState timerTaskRepeatPendantState2 = this.b;
            if (timerTaskRepeatPendantState == timerTaskRepeatPendantState2 && timerTaskRepeatPendantState2 == TimerTaskRepeatPendantState.REWARD) {
                return;
            }
            if (timerTaskRepeatPendantState2 != TimerTaskRepeatPendantState.REWARD) {
                z = false;
            }
            LJIIIIZZ(timerTaskPendantState);
            this.g = i;
            UIExtKt.ensureMainThread(new ALambdaS152S0110000_41(this, z, 3));
        }
    }

    public static void LJI(View view, View view2, long j, Interpolator interpolator, Interpolator interpolator2, float... fArr) {
        view.setVisibility(0);
        view2.setVisibility(0);
        view.setScaleX(0.0f);
        view.setScaleY(0.0f);
        ObjectAnimator scaleSmallXAnimator = ObjectAnimator.ofFloat(view2, "scaleX", 1.0f, 0.0f);
        Intrinsics.checkExpressionValueIsNotNull(scaleSmallXAnimator, "scaleSmallXAnimator");
        scaleSmallXAnimator.setDuration(j);
        ObjectAnimator scaleSmallYAnimator = ObjectAnimator.ofFloat(view2, "scaleY", 1.0f, 0.0f);
        Intrinsics.checkExpressionValueIsNotNull(scaleSmallYAnimator, "scaleSmallYAnimator");
        scaleSmallYAnimator.setDuration(j);
        AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.playTogether(scaleSmallXAnimator, scaleSmallYAnimator);
        animatorSet.setInterpolator(interpolator2);
        TimonTransmit.android_animation_Animator_addListener(animatorSet, new C154P(view, fArr, interpolator, view2));
        animatorSet.start();
    }
}
