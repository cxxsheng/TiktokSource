package com.ss.android.ugc.aweme.following.qa;

import X.C1425105bC;
import android.content.Context;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.util.TypedValue;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import androidx.appcompat.content.res.AppCompatResources;
import androidx.core.graphics.drawable.DrawableCompat;
import androidx.lifecycle.MutableLiveData;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.toast.DuxToast;
import com.bytedance.ies.dmt.ui.widget.DmtButton;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.ies.ugc.aweme.network.RetrofitFactory;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.api.Api;
import com.ss.android.ugc.aweme.aspect.utils.NoDoubleClickUtils;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import com.ss.android.ugc.aweme.base.utils.UnitUtils;
import com.ss.android.ugc.aweme.following.qa.QuestionAnswerDetailHeaderHolder;
import com.ss.android.ugc.aweme.following.qa.QuestionAnswerUtil;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.util.ColorUtil;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import defpackage.v2;
import io.reactivex.Observable;
import io.reactivex.Observer;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import io.reactivex.schedulers.Schedulers;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;

/* loaded from: classes23.dex */
public final class QuestionAnswerDetailHeaderHolder extends RecyclerView.ViewHolder {
    public final DmtTextView a;
    public final DmtTextView b;
    public final LinearLayout c;
    public final DmtButton d;
    public final ImageView e;
    public final LinearLayout f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public QuestionAnswerDetailHeaderHolder(Context context) {
        super(new LinearLayout(context));
        Intrinsics.checkNotNullParameter(context, "context");
        View view = this.itemView;
        Intrinsics.checkNotNull(view, "null cannot be cast to non-null type android.widget.LinearLayout");
        LinearLayout linearLayout = (LinearLayout) view;
        linearLayout.setOrientation(1);
        DmtTextView dmtTextView = new DmtTextView(context);
        dmtTextView.setMaxLines(2);
        dmtTextView.setEllipsize(TextUtils.TruncateAt.END);
        dmtTextView.getPaint().setFakeBoldText(true);
        dmtTextView.setTextSize(17.0f);
        dmtTextView.setTextColor(C1425105bC.LIZ(R.color.TextPrimary, 1, context));
        dmtTextView.setPadding(UnitUtils.dp2px(16.0d), UnitUtils.dp2px(8.0d), UnitUtils.dp2px(16.0d), 0);
        this.a = dmtTextView;
        linearLayout.addView(dmtTextView);
        LinearLayout linearLayout2 = new LinearLayout(context);
        linearLayout2.setOrientation(0);
        DmtTextView dmtTextView2 = new DmtTextView(context);
        dmtTextView2.setGravity(16);
        dmtTextView2.setTextSize(13.0f);
        dmtTextView2.setTextColor(ColorUtil.getColorWithAlpha(0.6f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(context, R.color.TextReverse3)));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(context, R.color.TextReverse3);
        this.b = dmtTextView2;
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, -2);
        layoutParams.weight = 1.0f;
        linearLayout2.addView(dmtTextView2, layoutParams);
        LinearLayout linearLayout3 = new LinearLayout(context);
        linearLayout3.setMinimumWidth(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 72, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
        linearLayout3.setOrientation(0);
        linearLayout3.setGravity(17);
        ImageView imageView = new ImageView(context);
        this.e = imageView;
        DmtButton dmtButton = new DmtButton(context, null, R.style.__res_0x7f1203af);
        dmtButton.getPaint().setFakeBoldText(true);
        this.d = dmtButton;
        float f = 16;
        LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
        layoutParams2.setMarginEnd(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 4, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
        linearLayout3.addView(imageView, layoutParams2);
        linearLayout3.setBackgroundResource(R.drawable.__res_0x7f082024);
        linearLayout3.addView(dmtButton);
        linearLayout3.setPadding(0, UnitUtils.dp2px(5.0d), 0, UnitUtils.dp2px(5.0d));
        linearLayout3.setVisibility(4);
        this.c = linearLayout3;
        linearLayout2.addView(linearLayout3);
        linearLayout2.setGravity(17);
        linearLayout2.setPadding(UnitUtils.dp2px(16.0d), UnitUtils.dp2px(8.0d), UnitUtils.dp2px(16.0d), UnitUtils.dp2px(8.0d));
        this.f = linearLayout2;
        linearLayout.addView(linearLayout2);
    }

    public final void h2(final Context context, final String questionId, final int i, final MutableLiveData<Boolean> hasCollected) {
        final int i2;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(questionId, "questionId");
        Intrinsics.checkNotNullParameter(hasCollected, "hasCollected");
        Drawable drawable = null;
        if (Intrinsics.areEqual(hasCollected.getValue(), Boolean.TRUE)) {
            ImageView imageView = this.e;
            i2 = 2;
            if (imageView != null) {
                Drawable drawable2 = AppCompatResources.getDrawable(context, R.drawable.__res_0x7f082f0e);
                if (drawable2 != null) {
                    DrawableCompat.setTint(drawable2, C1425105bC.LIZ(R.color.Primary2, 2, context));
                    drawable = drawable2;
                }
                imageView.setImageDrawable(drawable);
            }
            DmtButton dmtButton = this.d;
            if (dmtButton != null) {
                dmtButton.setText(R.string.__res_0x7f113246);
            }
        } else {
            ImageView imageView2 = this.e;
            if (imageView2 != null) {
                Drawable drawable3 = AppCompatResources.getDrawable(context, R.drawable.__res_0x7f082f15);
                if (drawable3 != null) {
                    DrawableCompat.setTint(drawable3, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(context, R.color.TextReverse));
                    drawable = drawable3;
                }
                imageView2.setImageDrawable(drawable);
            }
            DmtButton dmtButton2 = this.d;
            if (dmtButton2 != null) {
                dmtButton2.setText(R.string.__res_0x7f113245);
            }
            i2 = 1;
        }
        LinearLayout linearLayout = this.c;
        if (linearLayout != null) {
            linearLayout.setVisibility(0);
        }
        final LinearLayout linearLayout2 = this.c;
        if (linearLayout2 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(linearLayout2, new View.OnClickListener() { // from class: X.05XR
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    ViewEventTracker.onViewClick(view);
                    if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                        LIZ(this, view);
                    } else {
                        OperateMonitor.onClick(view, C05XR.class.getName());
                        LIZ(this, view);
                    }
                }

                public static void LIZ(C05XR c05xr, View view) {
                    String simpleName;
                    if (!NoDoubleClickUtils.isDoubleClick(linearLayout2)) {
                        final Context context2 = context;
                        final String str = questionId;
                        final int i3 = i;
                        final int i4 = i2;
                        final MutableLiveData mutableLiveData = hasCollected;
                        final QuestionAnswerDetailHeaderHolder questionAnswerDetailHeaderHolder = this;
                        QuestionAnswerUtil.LIZ(context2, new Function0<Unit>() { // from class: com.ss.android.ugc.aweme.following.qa.QuestionAnswerDetailHeaderHolder$setCollectStatus$3$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(0);
                            }

                            @Override // kotlin.jvm.functions.Function0
                            public /* bridge */ /* synthetic */ Unit invoke() {
                                QuestionAnswerDetailApi.LIZ.getClass();
                                Object objCreate = RetrofitFactory.createIRetrofitFactorybyMonsterPlugin(false).create(Api.LIZIZ).create(QuestionAnswerDetailApi.class);
                                Intrinsics.checkNotNullExpressionValue(objCreate, "create(...)");
                                Observable<BaseResponse> observableObserveOn = ((QuestionAnswerDetailApi) objCreate).collect(str, i3, i4).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread());
                                final MutableLiveData<Boolean> mutableLiveData2 = mutableLiveData;
                                final Context context3 = context2;
                                final QuestionAnswerDetailHeaderHolder questionAnswerDetailHeaderHolder2 = questionAnswerDetailHeaderHolder;
                                final String str2 = str;
                                final int i5 = i3;
                                observableObserveOn.subscribe(new Observer<BaseResponse>() { // from class: X.05XS
                                    @Override // io.reactivex.Observer
                                    public final void onComplete() {
                                    }

                                    @Override // io.reactivex.Observer
                                    public final void onSubscribe(Disposable d) {
                                        Intrinsics.checkNotNullParameter(d, "d");
                                    }

                                    @Override // io.reactivex.Observer
                                    public final void onError(Throwable e) {
                                        Intrinsics.checkNotNullParameter(e, "e");
                                        DuxToast.showText(context3, R.string.__res_0x7f113243);
                                    }

                                    @Override // io.reactivex.Observer
                                    public final void onNext(BaseResponse baseResponse) {
                                        BaseResponse t2 = baseResponse;
                                        Intrinsics.checkNotNullParameter(t2, "t");
                                        if (t2.status_code == 0) {
                                            if (Intrinsics.areEqual(mutableLiveData2.getValue(), Boolean.TRUE)) {
                                                DuxToast.showText(context3, R.string.__res_0x7f113240);
                                            } else {
                                                DuxToast.showText(context3, R.string.__res_0x7f113244);
                                            }
                                            MutableLiveData<Boolean> mutableLiveData3 = mutableLiveData2;
                                            Intrinsics.checkNotNull(mutableLiveData3.getValue());
                                            mutableLiveData3.setValue(Boolean.valueOf(!r0.booleanValue()));
                                            questionAnswerDetailHeaderHolder2.h2(context3, str2, i5, mutableLiveData2);
                                            return;
                                        }
                                        DuxToast.showText(context3, R.string.__res_0x7f113243);
                                    }
                                });
                                return Unit.INSTANCE;
                            }
                        });
                    }
                    try {
                        if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                            String strLIZ = v2.LIZ();
                            StringBuilder sb = new StringBuilder();
                            sb.append(System.currentTimeMillis());
                            sb.append(",2,");
                            sb.append(c05xr.toString());
                            sb.append(',');
                            if (view == null) {
                                simpleName = null;
                            } else {
                                simpleName = view.getClass().getSimpleName();
                            }
                            sb.append(simpleName);
                            sb.append(',');
                            sb.append(strLIZ);
                            C0XNL.LIZJ.LIZ(sb.toString());
                        }
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.fol.qa.QuestionAnswerDetailHeaderHolder$setCollectStatus$$inlined$setDebounceClickListener$1", "com_ss_android_ugc_aweme_following_qa_QuestionAnswerDetailHeaderHolder$setCollectStatus$$inlined$setDebounceClickListener$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                    }
                }
            });
        }
    }
}
