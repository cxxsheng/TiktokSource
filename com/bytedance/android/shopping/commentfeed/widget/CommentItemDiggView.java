package com.bytedance.android.shopping.commentfeed.widget;

import X.C0DXP;
import X.C0DXR;
import X.C0XNL;
import X.C344770DWu;
import X.C344780DWv;
import X.C345000DXr;
import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.android.ec.core.plugin.PluginResourcesKt;
import com.bytedance.android.ec.core.utils.EventBusWrapper;
import com.bytedance.android.ec.model.response.PromotionCommentActionDTO;
import com.bytedance.android.ec.model.response.PromotionProductCommentDTO;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import defpackage.v2;
import io.reactivex.Observer;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import java.util.Iterator;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS38S0210000_7;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes53.dex */
public final class CommentItemDiggView extends LinearLayout {
    public final TextView a;
    public final ImageView b;
    public C0DXR c;
    public C344770DWu d;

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
                CatcherTrace.reportThrowable(e, "c.b.a.sh.com49.w.CommentItemDiggView", "com_bytedance_android_shopping_commentfeed_widget_CommentItemDiggView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public final void LIZ(long j, boolean z) {
        if (z) {
            this.b.setImageResource(R.drawable.__res_0x7f081964);
        } else {
            this.b.setImageResource(R.drawable.__res_0x7f081965);
        }
        if (j > 0) {
            this.a.setText(C345000DXr.LIZ(j));
            return;
        }
        TextView textView = this.a;
        Context context = getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        textView.setText(PluginResourcesKt.pluginResources(context).getString(R.string.__res_0x7f11834d));
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CommentItemDiggView(final Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        this.c = new C0DXR((String) null, 0L, false, 15);
        LayoutInflater.from(context).inflate(R.layout.__res_0x7f0d0cef, this);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.gws);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        ImageView imageView = (ImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        this.b = imageView;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.gxs);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
        this.a = (TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(imageView, new View.OnClickListener() { // from class: com.bytedance.android.shopping.commentfeed.widget.CommentItemDiggView.1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ViewEventTracker.onViewClick(view);
                if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                    LIZ(this, view);
                } else {
                    OperateMonitor.onClick(view, AnonymousClass1.class.getName());
                    LIZ(this, view);
                }
            }

            public static void LIZ(AnonymousClass1 anonymousClass1, View view) {
                long j;
                long j2;
                String simpleName;
                CommentItemDiggView commentItemDiggView = CommentItemDiggView.this;
                C0DXR c0dxr = commentItemDiggView.c;
                boolean z = c0dxr.LIZIZ;
                long j3 = c0dxr.LIZJ;
                if (!z) {
                    j = 1;
                } else {
                    j = 2;
                }
                String str = c0dxr.LIZ;
                if (str != null) {
                    Context context2 = context;
                    final C344770DWu c344770DWu = commentItemDiggView.d;
                    if (c344770DWu != null) {
                        final C0DXP c0dxp = new C0DXP(Long.parseLong(str), j, j3);
                        final ALambdaS38S0210000_7 aLambdaS38S0210000_7 = new ALambdaS38S0210000_7(commentItemDiggView, context2, z, 1);
                        C344780DWv.a.getClass();
                        C344780DWv.LJJ(c0dxp).observeOn(AndroidSchedulers.mainThread()).subscribe(new Observer<PromotionCommentActionDTO>() { // from class: X.0DXN
                            @Override // io.reactivex.Observer
                            public final void onComplete() {
                            }

                            @Override // io.reactivex.Observer
                            public final void onError(Throwable e) {
                                Intrinsics.checkNotNullParameter(e, "e");
                            }

                            @Override // io.reactivex.Observer
                            public final void onSubscribe(Disposable d) {
                                Intrinsics.checkNotNullParameter(d, "d");
                            }

                            @Override // io.reactivex.Observer
                            public final void onNext(PromotionCommentActionDTO promotionCommentActionDTO) {
                                boolean z2;
                                long j4;
                                Object next;
                                PromotionCommentActionDTO t2 = promotionCommentActionDTO;
                                Intrinsics.checkNotNullParameter(t2, "t");
                                if (c0dxp.LIZIZ == 1) {
                                    z2 = true;
                                } else {
                                    z2 = false;
                                }
                                if (t2.getStatusCode() == 0) {
                                    C0DXP c0dxp2 = c0dxp;
                                    if (z2) {
                                        j4 = c0dxp2.LIZJ + 1;
                                    } else {
                                        j4 = c0dxp2.LIZJ - 1;
                                    }
                                    Function1<C0DXR, Unit> function1 = aLambdaS38S0210000_7;
                                    if (function1 != null) {
                                        function1.invoke(new C0DXR(String.valueOf(c0dxp2.LIZ), j4, z2, 8));
                                    }
                                    List<PromotionProductCommentDTO> value = c344770DWu.a.getValue();
                                    if (value != null) {
                                        C0DXP c0dxp3 = c0dxp;
                                        Iterator<T> it = value.iterator();
                                        while (true) {
                                            if (it.hasNext()) {
                                                next = it.next();
                                                Long id = ((PromotionProductCommentDTO) next).getId();
                                                long j5 = c0dxp3.LIZ;
                                                if (id != null && id.longValue() == j5) {
                                                    break;
                                                }
                                            } else {
                                                next = null;
                                                break;
                                            }
                                        }
                                        PromotionProductCommentDTO promotionProductCommentDTO = (PromotionProductCommentDTO) next;
                                        if (promotionProductCommentDTO != null) {
                                            promotionProductCommentDTO.setLiked(Boolean.valueOf(z2));
                                            promotionProductCommentDTO.setLikes(Long.valueOf(j4));
                                        }
                                    }
                                    EventBusWrapper.post(new C344790DWw(c0dxp.LIZ, z2, j4));
                                    return;
                                }
                                Function1<C0DXR, Unit> function12 = aLambdaS38S0210000_7;
                                if (function12 == null) {
                                    return;
                                }
                                function12.invoke(new C0DXR(String.valueOf(c0dxp.LIZ), c0dxp.LIZJ, !z2, 8));
                            }
                        });
                    }
                }
                CommentItemDiggView commentItemDiggView2 = CommentItemDiggView.this;
                boolean z2 = !z;
                if (z) {
                    j2 = j3 - 1;
                } else {
                    j2 = j3 + 1;
                }
                commentItemDiggView2.LIZ(j2, z2);
                try {
                    if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                        String strLIZ = v2.LIZ();
                        StringBuilder sb = new StringBuilder();
                        sb.append(System.currentTimeMillis());
                        sb.append(",2,");
                        sb.append(anonymousClass1.toString());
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
                    CatcherTrace.reportThrowable(e, "c.b.a.sh.com49.w.CommentItemDiggView$1", "com_bytedance_android_shopping_commentfeed_widget_CommentItemDiggView$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                }
            }
        });
    }
}
